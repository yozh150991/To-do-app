// Перевірка артбордів дизайну проти Theme.kt і design/README.md §5 (ADR-017).
// Запуск: node design/tools/audit.js [regex-імені-файлу]
// Потрібні Node і Playwright з Chromium. Рендерить кожен артборд у його розмірі з canvas.json,
// збирає стилі тексту (розмір, висота рядка, вага, шрифт) проти ролей Theme.kt, кольори поза Theme.kt,
// контраст тексту (4,5:1) і значків (3:1), цілі дотику менші за 48 dp (Web і Desktop — 40 dp),
// інтерактивні елементи без назви, кути, emoji, текст за межами (ADR-024), заголовок вище верхнього краю (ADR-030),
// коротке слово в кінці рядка й заголовок на два рядки без рівних рядків (ADR-032).
const { chromium } = require('playwright');
const fs = require('fs');
const path = require('path');
const DIR = path.join(__dirname, '..', 'canvas', 'project') + '/';
const canvas = JSON.parse(fs.readFileSync(DIR + 'canvas.json'));
const theme = fs.readFileSync(path.join(__dirname, '..', 'handoff', 'Theme.kt'), 'utf8');
const palette = [...new Set(theme.match(/0x[0-9A-Fa-f]{8}/g).map(h => '#' + h.slice(4).toUpperCase()))];
const only = process.argv[2] ? new RegExp(process.argv[2]) : null;

const SCALE = ['30px', '24px', '22px', '18px', '16px', '14px', '13px', '12px', '11px'];
// Ролі Theme.kt (Typography + AppTextStyles, ADR-024): розмір/висота рядка/вага, G — Geologica, R — Roboto, M — моноширинний.
const ROLES = new Set([
  'G 30/36/600', 'G 24/30/600', 'G 18/22/600', 'G 18/24/600', 'G 14/20/600',
  'R 22/28/500', 'R 16/22/400', 'R 16/22/500', 'R 16/30/400', 'R 14/20/400', 'R 14/20/500', 'R 14/20/700',
  'R 13/18/400', 'R 13/18/500', 'R 12/16/500', 'R 12/16/700', 'R 11/14/500',
  'M 13/18/400', 'M 14/20/400',
]);
// Блоки подій календаря Ф6b (absolute або data-event): висота показує тривалість (README §5 п. 8). Затемнення під листом (data-scrim) — не єдиний спосіб закрити лист. На Web і Desktop — вказівник, 40 dp (ADR-017).
const POINTER = /^(F7|F8|Web)/;
// Винятки з ADR-017 п. 1 і системний контекст із README §5 п. 17.
const SIZE_EXCEPT = /^(StatePl200|F81Pl200|ReminderNotifAsk|ReminderNotification|F9UrgentReminder|F9MorningSummary|ImportScript|F2ImportScript|MetricsScript|F4Instances|Tokens|TokensStates|TokensColors|Motion|F8)/;
// Контраст перевіряється й там, де кольори поза палітрою дозволені (віджети на шпалерах, вікно браузера): екран застосунку всередині — наш (ADR-025).
// Без перевірки контрасту лишаються тільки системні вікна, термінал і аркуші токенів.
const CONTRAST_EXCEPT = /^(ReminderNotifAsk|ReminderNotification|HomeShortcut|ImportScript|F2ImportScript|MetricsScript|F3Notifications|F5ReminderOtherPhone|F9MorningSummary|Motion|Tokens|F8)/;
// Вивід термінала й системний запит дозволу — не текст застосунку (ADR-032).
const TYPO_EXCEPT = /^(ImportScript|F2ImportScript|MetricsScript|ReminderNotifAsk)/;
const COLOR_EXCEPT = /^(ReminderNotifAsk|ReminderNotification|HomeShortcut|F4|F7|F8|Web|ImportScript|F2ImportScript|MetricsScript|F3Notifications|F5ReminderOtherPhone|F9MorningSummary|Motion|Tokens)/;
function summarize(out) {
  for (const [file, r] of Object.entries(out)) {
    const n = file.replace('.dc.html', '');
    const issues = [];
    if (!SIZE_EXCEPT.test(n)) { const bad = Object.keys(r.fontSizes).filter(s => !SCALE.includes(s)); if (bad.length) issues.push('шрифт ' + bad.join(',')); }
    if (!SIZE_EXCEPT.test(n) && Object.keys(r.fontFamilies).some(k => /^Roboto 600/.test(k))) issues.push('Roboto 600');
    if (!SIZE_EXCEPT.test(n) && !COLOR_EXCEPT.test(n)) { const bad = Object.keys(r.styles).filter(k => !ROLES.has(k)); if (bad.length) issues.push('стиль поза ролями ' + bad.map(k => k + ' «' + r.styles[k] + '»').join(', ')); }
    if (!COLOR_EXCEPT.test(n)) { const min = POINTER.test(n) ? 39.5 : 47.5; const st = r.smallTargets.filter(t => !(t.abs && /^F6b/.test(n)) && !t.inline && !t.scrim && (t.w < min || t.h < min)); if (st.length) issues.push('ціль менша за ' + Math.round(min) + ' ' + st.map(t => t.d).join('; ')); }
    if (!COLOR_EXCEPT.test(n)) { const c = Object.keys(r.offPalette).filter(k => !/^#(DDE3DD|1F2924|C3CBC4|E8EEF6|1B2636)$/.test(k)); if (c.length) issues.push('кольори ' + c.join(' ')); }
    const lc = r.lowContrast.filter(x => !x.disabled); if (lc.length && !CONTRAST_EXCEPT.test(n)) issues.push('контраст ' + lc.map(x => x.t + ' ' + x.cr).join('; '));
    if (r.noName.length) issues.push('без назви ' + r.noName.length);
    if (r.emoji.length) issues.push('emoji');
    if (r.titleAbove && r.titleAbove.length) issues.push('заголовок вище краю: ' + r.titleAbove.join('; ')); // ADR-030
    const apos = r.texts.filter(t => /[а-яіїєґ]['’][а-яіїєґ]/i.test(t)); if (apos.length) issues.push('апостроф не ʼ: ' + apos.map(t => t.slice(0, 30)).join('; ')); // README §5 п. 23
    if (!TYPO_EXCEPT.test(n) && r.hanging && r.hanging.length) issues.push('коротке слово в кінці рядка: ' + r.hanging.join('; ')); // README §5 п. 25
    if (!TYPO_EXCEPT.test(n) && !SIZE_EXCEPT.test(n) && r.unbalanced && r.unbalanced.length) issues.push('заголовок без рівних рядків: ' + r.unbalanced.join('; ')); // README §5 п. 25
    if (issues.length) console.log(n + ': ' + issues.join(' | '));
  }
}
(async () => {
  const b = await chromium.launch(process.env.HTTPS_PROXY ? { proxy: { server: process.env.HTTPS_PROXY } } : {});
  const out = {};
  const OUT = process.env.AUDIT_OUT || path.join(require('os').tmpdir(), 'design-audit');
  fs.mkdirSync(path.join(OUT, 'shots'), { recursive: true });
  for (const [file, bd] of Object.entries(canvas.boards)) {
    if (only && !only.test(file)) continue;
    const p = await b.newPage({ viewport: { width: bd.w, height: bd.h } });
    await p.goto('file://' + DIR + file, { waitUntil: 'networkidle' });
    await p.evaluate(() => document.fonts.ready);
    await p.waitForTimeout(150);
    await p.screenshot({ path: path.join(OUT, 'shots', file.replace('.dc.html', '.png')) });
    out[file] = await p.evaluate(({ palette, W, H }) => {
      const hex = c => { const m = c.match(/rgba?\(([^)]+)\)/); if (!m) return null; const v = m[1].split(/[ ,\/]+/).filter(Boolean).map(Number); const a = v.length > 3 ? v[3] : 1; return { r: v[0], g: v[1], b: v[2], a, hex: '#' + v.slice(0, 3).map(x => x.toString(16).padStart(2, '0')).join('').toUpperCase() }; };
      const lum = c => { const f = x => { x /= 255; return x <= 0.03928 ? x / 12.92 : Math.pow((x + 0.055) / 1.055, 2.4); }; return 0.2126 * f(c.r) + 0.7152 * f(c.g) + 0.0722 * f(c.b); };
      const ratio = (a, b) => { const l1 = lum(a), l2 = lum(b); return (Math.max(l1, l2) + 0.05) / (Math.min(l1, l2) + 0.05); };
      const blend = (top, bot) => ({ r: top.r * top.a + bot.r * (1 - top.a), g: top.g * top.a + bot.g * (1 - top.a), b: top.b * top.a + bot.b * (1 - top.a), a: 1 });
      const bgOf = el => { const stack = []; for (let e = el; e && e.nodeType === 1; e = e.parentElement) { const c = hex(getComputedStyle(e).backgroundColor); if (c && c.a > 0) { stack.push(c); if (c.a >= 1) break; } } let base = { r: 255, g: 255, b: 255, a: 1 }; for (let i = stack.length - 1; i >= 0; i--) base = blend(stack[i], base); return base; };
      const opacityOf = el => { let o = 1; for (let e = el; e && e.nodeType === 1; e = e.parentElement) o *= parseFloat(getComputedStyle(e).opacity); return o; };
      const r = { styles: {}, fontSizes: {}, offPalette: {}, lowContrast: [], smallTargets: [], noName: [], radii: {}, emoji: [], clipped: [], outside: [], letterSpacing: [], fontFamilies: {}, texts: [] };
      const all = [...document.body.querySelectorAll('*')];
      for (const el of all) {
        const cs = getComputedStyle(el);
        if (cs.display === 'none' || cs.visibility === 'hidden') continue;
        const rect = el.getBoundingClientRect();
        if (rect.width === 0 && rect.height === 0) continue;
        for (const prop of ['color', 'backgroundColor', 'borderTopColor', 'borderLeftColor', 'fill', 'stroke']) {
          if (prop.startsWith('border') && parseFloat(cs[prop.replace('Color', 'Width')]) === 0) continue;
          if (prop === 'color' && ![...el.childNodes].some(n => n.nodeType === 3 && n.textContent.trim())) continue;
          const c = hex(cs[prop]); if (!c || c.a === 0) continue;
          if (!palette.includes(c.hex)) { const k = c.hex + (c.a < 1 ? '@' + c.a.toFixed(2) : ''); r.offPalette[k] = (r.offPalette[k] || 0) + 1; }
        }
        const rad = cs.borderTopLeftRadius; if (rad && rad !== '0px') r.radii[rad] = (r.radii[rad] || 0) + 1;
        if (parseFloat(cs.letterSpacing) && cs.letterSpacing !== 'normal') r.letterSpacing.push(cs.letterSpacing + ' ' + (el.textContent || '').trim().slice(0, 30));
        const own = [...el.childNodes].filter(n => n.nodeType === 3).map(n => n.textContent).join('').trim();
        const isIcon = el.classList.contains('material-symbols-rounded');
        if (own && !isIcon) {
          const fs = cs.fontSize; const ff = cs.fontFamily.split(',')[0].replace(/"/g, '');
          r.fontSizes[fs] = (r.fontSizes[fs] || 0) + 1;
          const fam = /mono/i.test(cs.fontFamily) ? 'M' : /^"?Geologica/.test(cs.fontFamily) ? 'G' : 'R';
          const sk = fam + ' ' + parseFloat(fs) + '/' + (cs.lineHeight === 'normal' ? 'normal' : parseFloat(cs.lineHeight)) + '/' + cs.fontWeight;
          if (!(sk in r.styles)) r.styles[sk] = own.slice(0, 24);
          r.fontFamilies[ff + ' ' + cs.fontWeight] = (r.fontFamilies[ff + ' ' + cs.fontWeight] || 0) + 1;
          r.texts.push(own);
          if (/\p{Extended_Pictographic}/u.test(own)) r.emoji.push(own.slice(0, 40));
          const fg = hex(cs.color); const bg = bgOf(el); const op = opacityOf(el);
          const fgB = blend({ ...fg, a: fg.a * op }, bg);
          const cr = ratio(fgB, bg); const px = parseFloat(fs); const bold = parseInt(cs.fontWeight) >= 700;
          const large = px >= 24 || (bold && px >= 18.66);
          const disabled = el.closest('[disabled],[aria-disabled="true"]');
          if (cr < (large ? 3 : 4.5)) r.lowContrast.push({ t: own.slice(0, 40), cr: +cr.toFixed(2), fg: fg.hex + (op < 1 ? '·op' + op.toFixed(2) : fg.a < 1 ? '@' + fg.a.toFixed(2) : ''), bg: '#' + [bg.r, bg.g, bg.b].map(x => Math.round(x).toString(16).padStart(2, '0')).join('').toUpperCase(), fs, disabled: !!disabled });
          if ((el.scrollWidth > el.clientWidth + 1) && cs.overflow === 'hidden' && cs.textOverflow !== 'ellipsis') r.clipped.push(own.slice(0, 40));
        }
        if (isIcon && own) { /* icon contrast 3:1 */ const fg = hex(cs.color); const bg = bgOf(el); const op = opacityOf(el); const cr = ratio(blend({ ...fg, a: fg.a * op }, bg), bg); if (cr < 3 && !el.closest('[disabled],[aria-disabled="true"]')) r.lowContrast.push({ t: 'icon:' + own, cr: +cr.toFixed(2), fg: fg.hex, fs: cs.fontSize }); }
        const interactive = el.matches('button,a[href],input:not([type=hidden]),select,textarea,[role=button],[role=tab],[role=checkbox],[role=switch],[role=radio],[role=menuitem],[role=option],[role=link],[role=slider],[tabindex]:not([tabindex="-1"])');
        if (interactive) {
          // Посилання всередині речення — виняток WCAG 2.5.8 (inline).
          const inline = el.tagName === 'A' && [...el.parentElement.childNodes].some(n => n.nodeType === 3 && n.textContent.trim());
          const box = el.tagName === 'INPUT' && el.closest('label') ? el.closest('label').getBoundingClientRect() : rect;
          if (box.width < 47.5 || box.height < 47.5) r.smallTargets.push({ w: box.width, h: box.height, abs: cs.position === 'absolute' || el.hasAttribute('data-event'), scrim: el.hasAttribute('data-scrim'), inline, d: `${el.tagName.toLowerCase()}${el.getAttribute('role') ? '[' + el.getAttribute('role') + ']' : ''} ${Math.round(rect.width)}×${Math.round(rect.height)} "${(el.getAttribute('aria-label') || el.textContent || '').trim().slice(0, 30)}"` });
          const name = (el.getAttribute('aria-label') || el.getAttribute('aria-labelledby') || el.getAttribute('title') || el.textContent.replace(/\b[a-z_]+\b/g, '').trim() || (el.tagName === 'INPUT' && (el.labels?.length || el.placeholder)));
          if (!name) r.noName.push(el.outerHTML.slice(0, 120));
        }
        if (own && (rect.right > W + 1 || rect.bottom > H + 1) && cs.position !== 'fixed') { let hidden = false; for (let e = el.parentElement; e; e = e.parentElement) { const s = getComputedStyle(e); if (s.overflow === 'hidden') { const pr = e.getBoundingClientRect(); if (rect.right > pr.right + 1 || rect.bottom > pr.bottom + 1 || rect.left < pr.left - 1) hidden = true; } } r.outside.push((hidden ? '[cut] ' : '') + own.slice(0, 40)); }
      }
      // Заголовок екрана вище краю артборда: стовпець із justify-content: flex-end переповнився (ADR-030, Е5).
      r.titleAbove = [...document.querySelectorAll('h1, h2')].filter(h => { const b = h.getBoundingClientRect(); return b.height > 0 && b.top < -1 && h.textContent.trim(); }).map(h => h.textContent.trim().slice(0, 30));
      // Рядки тексту за блоками (ADR-032): однолітерне слово, «не», «із», «зі» не лишаються в кінці рядка;
      // заголовок від 18 px на кілька рядків має text-wrap: balance (у коді — LineBreak.Heading).
      const pl = document.documentElement.lang === 'pl';
      const SHORT = pl ? /(?:^|[\s(«„])(?:[зЗвВуУіІйЙаАоО]|[Нн]е|[Іі]з|[Зз]і|[wWzZiIaAoOuU])$/ : /(?:^|[\s(«„])(?:[зЗвВуУіІйЙаАоО]|[Нн]е|[Іі]з|[Зз]і)$/;
      const blocks = new Map(); const tw = document.createTreeWalker(document.body, NodeFilter.SHOW_TEXT); const rg = document.createRange();
      while (tw.nextNode()) {
        const t = tw.currentNode; const el = t.parentElement; if (!t.textContent.trim() || !el || el.closest('.material-symbols-rounded,style,script')) continue;
        let blk = el; while (blk && getComputedStyle(blk).display.startsWith('inline')) blk = blk.parentElement;
        if (!blk || /mono/i.test(getComputedStyle(blk).fontFamily)) continue;
        if (!blocks.has(blk)) blocks.set(blk, []);
        for (let i = 0; i < t.length; i++) { rg.setStart(t, i); rg.setEnd(t, i + 1); const rr = rg.getClientRects()[0]; if (rr && rr.height) blocks.get(blk).push([Math.round(rr.top / 4), t.textContent[i]]); }
      }
      r.hanging = []; r.unbalanced = [];
      for (const [blk, chs] of blocks) {
        const lines = []; let cur = null, txt = '';
        for (const [y, c] of chs) { if (cur !== null && y !== cur) { lines.push(txt); txt = ''; } cur = y; txt += c; }
        lines.push(txt); const ls = lines.map(x => x.replace(/\s+$/, '')).filter(x => x.trim());
        if (ls.length < 2) continue;
        ls.slice(0, -1).forEach(l => { if (SHORT.test(l)) r.hanging.push('…' + l.slice(-24)); });
        const cs = getComputedStyle(blk);
        if (parseFloat(cs.fontSize) >= 18 && (cs.textWrapStyle || cs.textWrap) !== 'balance' && !/balance/.test(cs.textWrap || '')) r.unbalanced.push(ls.join(' / ').slice(0, 40));
      }
      return r;
    }, { palette, W: bd.w, H: bd.h });
    out[file].title = bd.title; out[file].w = bd.w; out[file].h = bd.h;
    await p.close();
    process.stdout.write('.');
  }
  fs.writeFileSync(path.join(OUT, only ? 'partial.json' : 'audit.json'), JSON.stringify(out, null, 1));
  summarize(out);
  console.log('\nДеталі й знімки: ' + OUT);
  await b.close();
})();
