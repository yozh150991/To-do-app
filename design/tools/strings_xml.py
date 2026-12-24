#!/usr/bin/env python3
"""Збирає strings.xml для коду з каталогу design/handoff/strings/strings.tsv.

Запуск із кореня репозиторію: python3 design/tools/strings_xml.py
Потрібен лише Python 3 (без пакетів).

Що робить:
1. Читає каталог (key, status, uk, en, pl, where, boards, source) і перевіряє його:
   однакові плейсхолдери в усіх мовах, потрібні форми множини (en: one/other; uk, pl: one/few/many/other),
   апостроф ʼ (U+02BC) замість ' і ’ в uk (README §5 п. 23), статус «є» справді збігається з кодом,
   «нове» ще не існує, «змінено» й «прибрати» існують.
2. Ставить нерозривний пробіл U+00A0 після коротких слів в uk і pl (ADR-032, README §5 п. 25).
3. Пише повні файли (поточні рядки коду + зміни каталогу) у design/handoff/strings/out/:
   composeResources/values{,-uk,-pl}/strings.xml — для ui/src/commonMain/composeResources;
   android/values{,-uk,-pl}/strings.xml — для androidApp/src/main/res;
   web-html.json — тексти для webApp/src/wasmJsMain/resources/index.html.

Каталоги пізніших фаз лежать у design/handoff/strings/phases/<фаза>.tsv у тому самому форматі. Перевіряються
завжди всі; у файли потрапляє Ф1a, а фази — лише з ключем --with f1b,f2 (або --with all).

Ключ --keep-removed лишає рядки зі статусом «прибрати»: так файли можна покласти в код раніше,
ніж код перестане на них посилатися. --out ШЛЯХ пише файли в іншу теку.
"""
import json
import re
import sys
from pathlib import Path
from xml.etree import ElementTree as ET
from xml.sax.saxutils import escape

ROOT = Path(__file__).resolve().parents[2]
TSV = ROOT / "design/handoff/strings/strings.tsv"
OUT = ROOT / "design/handoff/strings/out"
KEEP_REMOVED = "--keep-removed" in sys.argv
if "--out" in sys.argv:
    OUT = Path(sys.argv[sys.argv.index("--out") + 1]).resolve()
COMPOSE = ROOT / "ui/src/commonMain/composeResources"
ANDROID = ROOT / "androidApp/src/main/res"
LANGS = {"en": "values", "uk": "values-uk", "pl": "values-pl"}
FORMS = {"en": ["one", "other"], "uk": ["one", "few", "many", "other"], "pl": ["one", "few", "many", "other"]}
PLACEHOLDER = re.compile(r"%(\d+)\$([sd])")
NBSP = "\u00a0"
SHORT = {
    "uk": ["з", "в", "у", "і", "й", "а", "о", "не", "із", "зі"],
    "pl": ["w", "z", "i", "a", "o", "u"],
}
errors = []


def nbsp(text, lang):
    if lang not in SHORT:
        return text
    words = "|".join(sorted(SHORT[lang], key=len, reverse=True))
    return re.sub(rf"(?<![\w%$])({words}) (?=\S)", lambda m: m.group(1) + NBSP, text, flags=re.IGNORECASE)


def parse_value(raw):
    if " || " in raw or re.match(r"^(one|few|many|other): ", raw):
        forms = {}
        for part in raw.split(" || "):
            q, _, text = part.partition(": ")
            forms[q.strip()] = text
        return forms
    return raw


def load_xml(path):
    strings, plurals = {}, {}
    if not path.is_file():
        return strings, plurals
    for e in ET.parse(path).getroot():
        if e.tag == "string":
            strings[e.get("name")] = e.text or ""
        elif e.tag == "plurals":
            plurals[e.get("name")] = {i.get("quantity"): i.text or "" for i in e}
    return strings, plurals


def placeholders(value):
    texts = value.values() if isinstance(value, dict) else [value]
    return {frozenset(m.group(0) for m in PLACEHOLDER.finditer(t)) for t in texts}


PHASES = ROOT / "design/handoff/strings/phases"
WITH = []
if "--with" in sys.argv:
    WITH = sys.argv[sys.argv.index("--with") + 1].split(",")


def read_catalogue():
    rows = read_file(TSV, "f1a")
    for f in sorted(PHASES.glob("*.tsv")):
        rows += read_file(f, f.stem)
    return rows


def read_file(path, phase):
    rows = []
    lines = path.read_text(encoding="utf-8").splitlines()
    header = lines[0].split("\t")
    for n, line in enumerate(lines[1:], start=2):
        if not line.strip() or line.startswith("#"):
            continue
        cells = line.split("\t")
        cells += [""] * (len(header) - len(cells))
        row = dict(zip(header, cells))
        row["line"] = n
        row["phase"] = phase
        rows.append(row)
    return rows


def check(row):
    key, status = row["key"], row["status"]
    if status == "прибрати":
        return
    values = {lang: parse_value(row[lang]) for lang in LANGS}
    kinds = {isinstance(v, dict) for v in values.values()}
    if len(kinds) != 1:
        errors.append(f"{key}: множина не в усіх мовах")
        return
    for lang, v in values.items():
        if isinstance(v, dict) and sorted(v) != sorted(FORMS[lang]):
            errors.append(f"{key}: форми {lang} {sorted(v)} замість {FORMS[lang]}")
        if not (v if isinstance(v, str) else all(v.values())):
            errors.append(f"{key}: порожній текст {lang}")
    base = placeholders(values["en"])
    for lang in ("uk", "pl"):
        if placeholders(values[lang]) != base and not isinstance(values[lang], dict):
            errors.append(f"{key}: плейсхолдери {lang} не як в en")
        if isinstance(values[lang], dict):
            want = {m.group(0) for m in PLACEHOLDER.finditer(values["en"]["other"])}
            for q, t in values[lang].items():
                if {m.group(0) for m in PLACEHOLDER.finditer(t)} != want:
                    errors.append(f"{key}/{q}: плейсхолдери {lang} не як в en other")
    uk = values["uk"] if isinstance(values["uk"], str) else " ".join(values["uk"].values())
    if "'" in uk or "’" in uk:
        errors.append(f"{key}: в uk апостроф має бути ʼ (U+02BC)")


def xml_text(text, android):
    text = escape(text)
    if android:
        text = text.replace("'", "\\'").replace('"', '\\"')
    return text


def write_xml(path, strings, plurals, android):
    path.parent.mkdir(parents=True, exist_ok=True)
    out = ['<?xml version="1.0" encoding="utf-8"?>',
           "<!-- Згенеровано design/tools/strings_xml.py з design/handoff/strings/strings.tsv. -->",
           "<resources>"]
    for key, text in strings.items():
        out.append(f'    <string name="{key}">{xml_text(text, android)}</string>')
    for key, forms in plurals.items():
        out.append(f'    <plurals name="{key}">')
        for q, t in forms.items():
            out.append(f'        <item quantity="{q}">{xml_text(t, android)}</item>')
        out.append("    </plurals>")
    out.append("</resources>")
    path.write_text("\n".join(out) + "\n", encoding="utf-8")


def main():
    all_rows = read_catalogue()
    seen = set()
    for row in all_rows:
        if row["key"] in seen and row["status"] == "нове":
            errors.append(f"{row['key']}: ключ двічі ({row['phase']})")
        seen.add(row["key"])
        check(row)
    rows = [r for r in all_rows if r["phase"] == "f1a" or "all" in WITH or r["phase"] in WITH]
    counts = {}
    for r in all_rows:
        if r["status"] != "прибрати":
            counts[r["phase"]] = counts.get(r["phase"], 0) + 1
    print("Ключів за фазами:", ", ".join(f"{k} {v}" for k, v in counts.items()))
    report = {"є": 0, "змінено": 0, "нове": 0, "прибрати": 0}
    web = {}
    for target, base_dir in (("common", COMPOSE), ("android", ANDROID)):
        current = {lang: load_xml(base_dir / d / "strings.xml") for lang, d in LANGS.items()}
        merged = {lang: (dict(s), dict(p)) for lang, (s, p) in current.items()}
        for row in rows:
            where = row["where"] or "common"
            key, status = row["key"], row["status"]
            exists = key in current["en"][0] or key in current["en"][1]
            if status == "прибрати":
                if where != target and not exists:
                    continue
                if not exists and target == "common":
                    errors.append(f"{key}: «прибрати», але ключа немає в коді")
                if not KEEP_REMOVED:
                    for lang in LANGS:
                        merged[lang][0].pop(key, None)
                        merged[lang][1].pop(key, None)
                if exists:
                    report[status] += 1
                continue
            if where != target:
                continue
            report[status] += 1
            if status == "нове" and exists:
                errors.append(f"{key}: «нове», але вже є в коді")
            if status in ("є", "змінено") and not exists and target == "common":
                errors.append(f"{key}: «{status}», але ключа немає в коді")
            for lang in LANGS:
                value = parse_value(row[lang])
                if status == "є":
                    code = current[lang][1].get(key) if isinstance(value, dict) else current[lang][0].get(key)
                    if code is not None and code.replace(NBSP, " ") != (value if isinstance(value, str) else value):
                        errors.append(f"{key}: «є», але в коді {lang} інакше: {code!r}")
                if isinstance(value, dict):
                    merged[lang][1][key] = {q: nbsp(t, lang) for q, t in value.items()}
                    merged[lang][0].pop(key, None)
                else:
                    merged[lang][0][key] = nbsp(value, lang)
        sub = "composeResources" if target == "common" else "android"
        for lang, d in LANGS.items():
            s, p = merged[lang]
            if target == "android" and lang != "en":
                s = {k: v for k, v in s.items() if any(r["key"] == k and r["where"] == "android" for r in rows)}
                p = {k: v for k, v in p.items() if any(r["key"] == k and r["where"] == "android" for r in rows)}
            write_xml(OUT / sub / d / "strings.xml", s, p, android=target == "android")
    for row in rows:
        if row["where"] == "web-html":
            report[row["status"]] += 1
            web[row["key"]] = {lang: nbsp(row[lang], lang) for lang in LANGS}
    (OUT / "web-html.json").write_text(json.dumps(web, ensure_ascii=False, indent=1) + "\n", encoding="utf-8")
    print("Каталог:", ", ".join(f"{k} {v}" for k, v in report.items()))
    if errors:
        print("\n".join("ПОМИЛКА " + e for e in errors))
        sys.exit(1)
    print("Файли:", OUT)


if __name__ == "__main__":
    main()
