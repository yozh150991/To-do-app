# Знак To-do — файли для перенесення в код (ADR-033)

Знак — чекбокс зі списку задач: лаймова рамка й галочка (`tertiaryContainer` `#C5F04A`) на ялиновому тлі (`primary` `#0B5B45`). Артборд «Знак To-do» (`design/canvas/project/TokensBrand.dc.html`) показує побудову, розміри й правила.

| Файл | Куди | Примітка |
| --- | --- | --- |
| `ic_launcher.xml` | `androidApp/src/main/res/mipmap-anydpi/` | `<adaptive-icon>` з трьома шарами; `android:icon` і `android:roundIcon` у маніфесті |
| `ic_launcher_background.xml`, `ic_launcher_foreground.xml`, `ic_launcher_monochrome.xml` | `androidApp/src/main/res/drawable/` | 108 dp, знак у безпечній зоні 66 dp; `monochrome` — тематичний значок Android 13+ |
| `ic_stat_todo.xml` | `androidApp/src/main/res/drawable/` | Значок сповіщення 24 dp, лише альфа-канал; `setSmallIcon(R.drawable.ic_stat_todo)`, `setColor(primary)` |
| `favicon.svg` | `webApp/src/wasmJsMain/resources/` | Спрощений рисунок для 16 px; `<link rel="icon" type="image/svg+xml">` |
| `mark-maskable.svg` | Web manifest (Ф7) | Повний квадрат тла; PNG 192 і 512 з `"purpose": "maskable"` |
| `mark-rounded.svg` | Desktop (Ф8) | Заокруглений квадрат; `Window(icon = painterResource(...))`, `.ico` 16–256, `.icns`, PNG 512 для пакетів |

Від 24 px і менше беріть спрощений рисунок (`favicon.svg`), від 32 px — рисунок сітки 108 dp.
