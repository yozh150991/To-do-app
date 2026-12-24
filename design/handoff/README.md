# Handoff дизайну Ф1a: що брати в код і як

Цей пакет зібрано 19 грудня 2026 року з гілки `docs/design-f1a` на коміті `8600da6` (ADR-033, 241 артборд). Він охоплює всі артборди: для Ф1a — що з дизайну потрапляє в код у кожному PR плану `docs/plans/F1A_PLAN.md` і звідки брати кожне значення (розділи 4–8), для Ф1b–Ф9 і Ф8.1 — еталони, рішення, ADR, нотатки й тексти кожного артборда (розділ 9). Історія рішень лишається в `design/README.md` і `docs/ADR/`; тут — лише те, що потрібно розробнику.

У збірку тека `design/` не входить. Файли звідси копіюються в модулі, як сказано нижче.

## 1. Що в теці

| Шлях | Що це | Куди в коді |
| --- | --- | --- |
| `Theme.kt` | Палітра двох тем, шрифти, форми, розміри, рух (`AppMotion`), ролі поза Material 3 (`AppColors`, `ProjectColor`, `ListGroup`) | `ui/src/commonMain/kotlin/io/github/yozh150991/todo/ui/Theme.kt` |
| `fonts/geologica_semibold.ttf`, `fonts/OFL-Geologica.txt` | Geologica 600 (статичний екземпляр змінного шрифту, wght 600, решта осей за замовчуванням), кирилиця й латиниця з польськими літерами, 139 КБ, SIL OFL 1.1 | `ui/src/commonMain/composeResources/font/`; ліцензію — поруч або в «Про застосунок» |
| `icons/f1a/` | 60 значків Material Symbols Rounded (wght 400, FILL 0, GRAD 0, 24 dp) — усі, що є на артбордах Ф1a | `ui/src/commonMain/composeResources/drawable/` |
| `icons/later/` | 103 значки пізніших фаз (Ф1b–Ф9) | Брати з фазою, не раніше |
| `brand/` | Знак To-do: адаптивний значок, значок сповіщення, favicon, SVG для Desktop; таблиця «файл — куди» в `brand/README.md` | Як у `brand/README.md` |
| `strings/strings.tsv` | Каталог рядків інтерфейсу Ф1a: ключ, статус, uk, en, pl, де живе, артборди, джерело | Джерело для генератора |
| `strings/out/` | Згенеровані повні `strings.xml` (поточні рядки коду + каталог) і `web-html.json` | `composeResources/values*/`, `androidApp/src/main/res/values*/`, `index.html` |
| `strings/phases/*.md` | Тексти артбордів Ф1b–Ф9 і Ф8.1 (uk), по фазі й артборду, з ключами каталогу Ф1a там, де рядок уже є | Довідка: що саме на артборді |
| `strings/phases/*.tsv` | Каталоги рядків пізніших фаз у форматі `strings.tsv`: 1 002 ключі з en і pl | Генератор із `--with <фаза>` на старті фази |
| `BOARDS.md` | Усі 241 артборд: 76 Ф1a по PR плану, 165 пізніших по фазах з рішеннями, ADR і нотатками | — |
| `screens/` | Еталонні PNG усіх 241 артборда (1×, 256 кольорів) | Для порівняння зі скріншотами Roborazzi; кольори брати з `Theme.kt`, не з PNG |

Інструменти: `design/tools/audit.js` (перевірка артбордів, README §5 п. 20) і `design/tools/strings_xml.py` (каталог → `strings.xml`).

## 2. Що перевірено перед збиранням

- Канвас-артефакт «To-do app — дизайн Ф1a» (версія `1797629944-b5bf`) і `design/canvas/project/` збігаються побайтово: 242 файли, sha256 однакові.
- `node design/tools/audit.js` по всіх 241 артборду — без зауважень (стилі тексту лише ролями `Theme.kt`, кольори з палітри, контраст, цілі 48 dp, підписи, переноси).
- `python3 design/tools/strings_xml.py` — каталог без помилок: однакові плейсхолдери в трьох мовах, усі форми множини, апостроф ʼ в uk, статус «є» збігається з кодом.
- Пробна збірка на копії `main` з пакетом: компілюється, усі значки й шрифт рендеряться, `StringResourcesTest` пройдено — розділ 7.

## 3. Як працювати з пакетом

1. Знайти свій PR у розділі 4 і в `BOARDS.md`.
2. Відкрити артборди цього PR: HTML у `design/canvas/project/` (точні розміри, відступи, стани; відкривається в браузері) і PNG у `screens/` для швидкого погляду.
3. Значення брати лише з `Theme.kt`: колір — роль (`MaterialTheme.colorScheme.*`, `AppTheme.colors.*`), текст — роль `MaterialTheme.typography.*` або `AppTheme.textStyles.*` без `copy(fontWeight = …)` на місці (ADR-024). Hex і sp із HTML у код не переносити.
4. Рядки — з `strings/out/`. Новий рядок, якого немає в каталозі, додати спершу в `strings.tsv` (три мови) і перегенерувати.
5. Поведінка, якої не видно на картинці (рух, вібрація, фокус, Undo), — у правилах `design/README.md` §5, нотатках §10 і в ADR, названих у розділі 4.
6. Після PR — скріншоти Roborazzi порівняти з PNG артбордів тих самих станів; розбіжність або виправити, або описати в PR.

## 4. Що робити в кожному PR

Номери — з `docs/plans/F1A_PLAN.md` §3. PR 0 — пропозиція цього пакета: тема й ресурси окремо від екранів, щоб наступні PR не тягнули по 200 файлів ресурсів і перезапис усіх скріншотів. План не змінено; якщо PR 0 не потрібен, його кроки йдуть першими в PR 1.

### PR 0 · Тема й ресурси (пропозиція)

Артборди: `Tokens`, `TokensStates`, `TokensColors`, `Motion`, `TokensBrand`, `TodayDark`, `QuickAddDark`, `StatePl200`.

1. `Theme.kt` → `ui/.../ui/Theme.kt`; з `App.kt` прибрати `LightColors`, `DarkColors` і старий `AppTheme` (новий `AppTheme` має ті самі виклики `AppTheme { … }`).
2. `fonts/geologica_semibold.ttf` → `composeResources/font/`; передати `displayFont = FontFamily(Font(Res.font.geologica_semibold))` з `App`. Без цього кроку заголовки йдуть системним шрифтом.
3. Значки `icons/f1a/` → `composeResources/drawable/`; власні значки замінити (таблиця в розділі 5). Бібліотеку `material-icons` не додавати (ADR-011).
4. Рядки: `strings/out/composeResources/values*/strings.xml` → `composeResources/values*/`. Поки код посилається на ключі зі статусом «прибрати», генерувати з `--keep-removed`; прибрати їх у PR, що міняє відповідний екран.
5. Знак застосунку з `brand/` (ADR-033): `mipmap-anydpi/ic_launcher.xml`, шари в `drawable/`, `android:icon` і `android:roundIcon` у маніфесті; тема вікна в `values-night` (темне вікно старту в темній темі) і `windowSplashScreenBackground` у `values-v31`; `app_name` «To-do» (`strings/out/android/`); `favicon.svg` і `<title>To-do</title>` у `webApp`; `Window(icon = …)` у `desktopApp` з `brand/mark-rounded.svg`. Без `core-splashscreen`.
6. Кольори пріоритету в `TaskRow.kt` і свайпів у `Swipe.kt` — на `AppTheme.colors` і ролі теми (відповідність — у коментарі на початку `Theme.kt`).
7. `LineBreak.Heading` уже в ролях заголовків `Theme.kt` (ADR-032); нерозривні пробіли в uk і pl ставить генератор рядків. На Web і Desktop перевірити, як Skia балансує рядки.
8. Перезаписати еталони `ui/screenshots/`: зміняться всі. Додати темну тему й шрифт 200 % (`StatePl200`) у набір Roborazzi.

### PR 1 · Каркас екранів

Артборди: `WideExpanded`, `WideMedium`, `WideLarge`, `WideXL`, `WideNotesEmpty`, `HomeShortcut`, `StateSkeleton`, `StateDbError`, `StateDbCorrupt`, `StateLowSpace`, шість `Web*`.

- Навігація: чотири вкладки, `NavigationBarItem(alwaysShowLabel = true)` з одним розміром підпису на всі вкладки за найдовшим підписом мови (`TextMeasurer`, не менше 11 sp, ADR-025); FAB 56 dp, кут 16 dp, тінь рівня 3, піднімається над snackbar; `contentPadding` списків знизу 88 dp плюс висота `SnackbarHost`, поки snackbar видно (ADR-019, ADR-030).
- Широкий екран: medium — власна панель деталей поверх `ListDetailPaneScaffold` (ADR-007 п. 11); expanded — панель `surfaceContainerHigh` з кутом 28 dp і закриттям `Esc`; large і extra-large — розгорнутий `WideNavigationRail` з FAB угорі й `supportLargeAndXLargeWidth = true`, на XL поля й опис поруч (ADR-014, ADR-018). Опис тягнеться до низу панелі, порожній — `placeholder` «Додати опис» (ADR-010).
- Стани бази: завантаження (скелет), помилка відкриття з «Спробувати ще раз», «Експортувати копію» й «Технічні деталі»; пошкоджена база окремо від тимчасової помилки, кнопка під кожним кроком (ADR-008 C11, ADR-012); брак місця з `ACTION_MANAGE_STORAGE` (ADR-014). Сирий текст винятку — лише в «Технічних деталях», решта — через `ErrorReason` (ADR-028).
- Web: вкладка-дублікат, приватне вікно, підказка й відповіді про постійне сховище — Compose-екрани; «немає WebGL 2» — HTML в `index.html` (Compose без WebGL не стартує), тексти в `strings/out/web-html.json`.
- Ярлик і віджет «Нова задача»: `res/xml/shortcuts.xml` і `AppWidgetProvider` з однією кнопкою (без Glance) на прозору activity з Quick Add (ADR-015).

### PR 2 · Схема v3 і домен

Артбордів немає. Дизайн чекає від домену: лічильники `DeferredTodoistNodeDao` (загальний і за проєктом, ADR-015, ADR-022), дату останньої копії й стан першого запуску в `SettingsStore` (ADR-015), групу Undo для піддерева й злиття однакових дій (ADR-014 п. 2, ADR-029).

### PR 3a · Списки

Артборди: `Main`, `Inbox`, `Upcoming`, `Browse`, `Settings`, `StateEmpty`, `StateCompleted`, `StateTodayDone`, `StateUpcomingEmpty`, `UpcomingShifted`, `StateUndoMerged`, `StateRescheduled`, `StateLongTitle`.

- Група списку — `Surface` кольору `tile` з `ListGroup.Shape`, рядки без форми, `HorizontalDivider` з відступом `ListGroup.TaskDividerInset`; фокус — кільце всередині рядка (ADR-012).
- Рядок задачі: пріоритет лише формою чекбокса (README §5 п. 3); дата нейтральна, сьогодні — `primary` і Medium, прострочена — `error`, Medium і значок; «сьогодні», «завтра» з малої (ADR-013); дедлайн «ще N днів» з множиною (ADR-009).
- «Сьогодні»: групи «Прострочені» з «Перенести всі», «Заплановані», «Дедлайн сьогодні»; «На сьогодні все» з виконаними за день і «Відкрити «Майбутні»» (ADR-014); рядок «Ще в Todoist: N» під шапкою, поки є відкладені (ADR-022).
- «Майбутні»: смуга 7 днів від завтра, сусідній тиждень — `AnimatedContent` з `AppMotion.SharedAxisSlide`, дотик до дня лише прокручує (ADR-011); `first_page` лише коли смуга зсунута (ADR-020); заголовок дня — клікабельний рядок із `heading()` і плюсом, відкриває Quick Add з датою (ADR-031).
- «Огляд»: проєкти, «Застосунок» → «Налаштування», «Резервна копія» з датою останньої копії, «Ще в Todoist» (ADR-014, ADR-015). Порожні «Вхідні» — три приклади, що відкривають Quick Add з текстом (ADR-012).
- Snackbar: «Відмінити» без таймера з «×»; однакові дії одного екрана зливаються (`snackbar_*_many`); `animateItem` для переїзду після зміни дати; фокус на наступний рядок після зникнення й на відновлений після Undo; помилка зі значком, у черзі (ADR-007, ADR-013, ADR-029). Тести Undo, що чекають 6 с, переписати.
- Налаштування: перемикач — `Modifier.toggleable(role = Role.Switch)` на всьому рядку, `Switch(onCheckedChange = null)` (ADR-017); «Видалити всі дані…» — після успішного запису копії (ADR-014).

### PR 3b · Деталі, дата, свайпи

Артборди: `TaskDetail`, `StateDetailEmpty`, `StateSwipe`, `StateDatePicker`, `StateProjectPicker`, `StateInvalidInput`, `StateMoveMenu`, `FlowMoveAll`, `WideCompleted`.

- Лист деталей: `ModalBottomSheet` без `fillMaxHeight()`, `skipPartiallyExpanded = true`, типовий `scrimColor`, без власних анімацій і без вимкнення predictive back (ADR-009–011).
- Картка полів — `Surface` з `ListGroup.Shape`, рядки — `ListItem` з `overlineContent`, `headlineContent`, `trailingContent`, висота від `ListGroup.PropertyRowMinHeight`; пріоритет — сегменти p1–p4 останньою частиною тієї ж картки, власний компонент із явними кольорами меж, не `SegmentedButton` (ADR-013, ADR-024, ADR-030). Без `snackbar_updated` у деталях (ADR-029).
- Свайп: вправо — виконати (`primary`), вліво — запланувати (`primaryContainer`); вібрація на порозі й `DRAG_START` з API 34, на 30–33 `CONFIRM` після свайпу до виконання; виконання чекбоксом — `CONFIRM` (Android 11+); повернення й вихід рядка за `AppMotion.ShortMillis` (ADR-009, ADR-010).
- Шторка дати: швидкі варіанти діють одразу, календар і час — через «Готово» (README §5 п. 15). Меню порядку («Перемістити вгору / вниз») не закривається після кроку (ADR-030).
- Після виконання з панелі на широкому екрані панель лишається на виконаній задачі (ADR-029).

### PR 4 · Підзадачі

Артборди: `FlowSubtasks`, `FlowSubtaskMenu`, `FlowDeleteParent`. «Додати підзадачу» в деталях кожної задачі, «Зробити підзадачею…» і «Підняти рівень» у меню (ADR-019); рядок підзадачі в деталях без проєкту (ADR-031); видалення батька без діалогу, одне «Відмінити» на піддерево (ADR-014 п. 2).

### PR 5 · Проєкти

Артборди: `FlowProjectNew`, `FlowProjectDelete`. Колір — один із семи `ProjectColor`; назва мітки на тонованому чипі — `onSurface`, колір має лише значок (ADR-017). Червона заливка кнопки лише для незворотного (ADR-018).

### PR 6 · Базовий Quick Add

Артборди: `QuickAdd`, `QuickAddEmpty` (і `QuickAddDark` з PR 0). Один ряд властивостей: кнопка після розпізнавання стає чипом зі значенням; скасування — дотик до підсвіченого слова (ADR-006 відхилення 2). «Додано: … · Відмінити» над полем, без таймера; дотик до рядка відкриває задачу (ADR-025, ADR-029). Чернетка — у `SavedStateHandle`. Приклади з порожніх «Вхідних» (`empty_example_*`) додати в golden-таблицю парсера.

### PR 7 · Авто-нагадування

Артборди: `ReminderNoExact`, `ReminderNotifAsk`, `ReminderNotifDenied`, `ReminderNotification`, `ReminderNotificationActed`, `ReminderWeb`, `SettingsXiaomi`. `POST_NOTIFICATIONS` — після першого нагадування (ADR-008); значок `ic_stat_todo` і `setColor(primary)` (ADR-033); дії «Виконати», «Відкласти на 1 год», «Завтра»; після дії сповіщення оновлюється з `setOnlyAlertOnce(true)` і дією Undo (ADR-029); банер Xiaomi за `Build.MANUFACTURER` з `ACTION_APPLICATION_DETAILS_SETTINGS` (ADR-015). Рядки сповіщень — у `strings/out/android/`.

### PR 8 · Backup і restore

Артборди: `FlowBackup`, `FlowRestorePreview`, `FlowRestoreBusy`, `FlowRestoreDone`, `StateImportReport`, `StateBackupDue`, `FlowClearData`. Кнопки довгих дій зі станом `Busy` і прогресом, «Скасувати» лишає сховище порожнім (ADR-029); перевірка без рядка `ExternalIdentity`, з поясненням про секції й мітки (ADR-030); банер після 7 днів без копії (ADR-015).

### PR 9 · Імпорт із Todoist

Артборди: `StateFirstRun`, `FlowImportPreview`, `FlowImportDone`, `FlowTodoistDeferred`, `ImportScript`, `TodayDeferred`, `TodayDeferredDone`. Перший запуск — без FAB, з «Почати з нуля» (ADR-023, ADR-025); вивід скрипта `tools/todoist-oneshot/` — за артбордом `ImportScript` (українською, це інструмент власника).

### PR 10 · Реліз і приймання

Артборд `MetricsScript`: вивід `tools/dogfood-metrics/week.ts` (ADR-022).

### Не в Ф1a

`StateDrag` — перетягування, Ф1b. Решта 165 артбордів — розділ 9 і `BOARDS.md`, «Пізніші фази».

## 5. Значки: що замінити

| Зараз у `drawable/` | Замінює |
| --- | --- |
| `ic_back.xml` | `ic_arrow_back.xml` |
| `ic_check.xml` (свайп «виконати») | `ic_check.xml` з `icons/f1a/` |
| `ic_clear.xml` | `ic_close.xml` |
| `ic_deadline.xml` | `ic_hourglass_empty.xml` |
| `ic_delete.xml` | `ic_delete.xml` з `icons/f1a/` |
| `ic_description.xml` | `ic_notes.xml` |
| `ic_more.xml` | `ic_more_vert.xml` |
| `ic_priority.xml` | `ic_flag.xml` |
| `ic_project.xml` | `ic_tag.xml` |
| `ic_schedule.xml` (дата, свайп «запланувати») | `ic_calendar_today.xml` у рядку й полі; `ic_calendar_month.xml` — вкладка «Майбутні» |
| `ic_time.xml` | `ic_schedule.xml` з `icons/f1a/` (годинник; так зветься в Material Symbols) |
| `ic_tab_today.xml`, `ic_tab_inbox.xml`, `ic_tab_upcoming.xml`, `ic_tab_browse.xml` | `ic_today.xml`, `ic_inbox.xml`, `ic_calendar_month.xml`, `ic_grid_view.xml` |

Галочка чекбокса й ілюстрації 64 dp порожніх станів лишаються власними SVG (ADR-011). Файли значків — з `google/material-design-icons@10ecc14` (Apache 2.0): у кожному прибрано `android:tint="?attr/colorControlNormal"` і `@android:color/white` замінено на `#FF000000`, бо Compose-ресурси не знають атрибутів теми Android; колір дає `Icon(tint = …)`. Артборди показують значки з оптичним розміром 20–24; вектори — 24 dp, різниця на 20 dp непомітна.

## 6. Рядки

`strings/strings.tsv` — 391 ключ: 36 без змін, 18 змінено, 323 нові, 14 прибрати. Статус рахується проти `composeResources` у `main`.

- **Джерела перекладу.** en і pl з колонкою джерела «main» чи «ADR-0xx» — затверджені раніше. Там, де джерело — «дошка», uk узято з артборда, а en і pl — переклад цього пакета: його варто переглянути (особливо pl), перш ніж рядки підуть у реліз.
- **Де живе рядок:** `common` — `ui/src/commonMain/composeResources`; `android` — `androidApp/src/main/res` (назва застосунку, ярлик, сповіщення); `web-html` — `index.html` до старту Compose.
- **Генератор** ставить U+00A0 після коротких слів uk (з, в, у, і, й, а, о, не, із, зі) і pl (w, z, i, a, o, u) — ADR-032. Тест, що падає на звичайному пробілі після цих слів, — частина ADR-032 і лягає в PR 0.
- **Дати.** Застосунок форматує дати власними масивами (`weekday_*`, `month_*`, як у `main`). Для заголовків днів і TalkBack додано повні назви днів (`weekday_full_*`), знахідний відмінок («на середу», `weekday_acc_*`), родовий місяця («7 грудня», `month_gen_*`) і назву місяця («Грудень 2026», `month_title_*`).
- **Каталоги пізніших фаз** — `strings/phases/<фаза>.tsv`, той самий формат. Генератор перевіряє їх щоразу (дублікати ключів між фазами, плейсхолдери, форми множини, апостроф ʼ), але в `out/` кладе лише з `--with f1b,f2` чи `--with all`. Колонка «джерело» тут здебільшого порожня: усі en і pl пізніших фаз — переклад цього пакета, його варто переглянути. Тексти, що не є рядками застосунку (приклади даних, назви пристроїв, підписи дошки), у каталоги не взято. Перед стартом фази каталог звіряють із тодішніми макетами й специфікацією.
- **TalkBack і дати.** Підпис поля «%1$s: %2$s. Змінити» (`field_change_a11y`) бере повну дату («понеділок, 7 грудня»), а не скорочену з крапкою, інакше виходить «груд.. Змінити». Артборди виправлено так само.
- **Польська вичитка (ADR-034).** pl-колонку всіх каталогів звірено зі словником ADR-028 і рядками `main`; виправлено 30 ключів:
  - «Termin» як час задачі → «Godzina zadania», «o godzinie zadania»: `reminder_at_due`, `reminder_anchor_due`, `reminder_due_needs_time_hint`, `settings_auto_reminder_at_due`, `quick_add_reminder_before_a11y`; у фільтрі `field_due` → «Data lub termin ostateczny», `query_explain_p1_next7` так само;
  - «po terminie» → «Zaległe»: `overdue_by_days`, `overdue` (Ф4), `cal_overdue_block`, `overdue_a11y` (Ф8.1, «Zaległa płatność»);
  - кількість після двокрапки: `project_delete_body`, `section_delete_body`, `import_done_summary`, `backup_restore_needs_empty`; форма `other` у `cloud_down_body` і `web_offline_banner`;
  - назви вкладок у лапках: `open_upcoming`, `open_today`, `deferred_names_note`, `deferred_recurring_file_hint`;
  - словник і стиль: `urgent_done` «Zrobione» → «Ukończ», `filters_builtin` «Gotowe» → «Wbudowane», `end_label` → «Koniec», `sub_repeat_yearly` → «rocznie» (пара до «miesięcznie»), `shortcut_close` → «okno dialogowe», `subs_empty_body` → «termin ważności», `quick_add_reminder_daily_a11y`, `location_needs_always_body`, `restore_cancel_note`.

  Вичитку зроблено без носія мови: перед релізом польської версії рядки варто показати людині, для якої польська рідна.
- **Апостроф** в en (`doesn't`) у `composeResources` лишається як є; в `android/` генератор екранує його (`\'`), як вимагає aapt.

## 7. Пробна збірка

Пакет поклали на копію `main` (`f3fe6f8`): `Theme.kt`, шрифт, 60 значків `icons/f1a/`, рядки з `--keep-removed`, з `App.kt` прибрано старі `LightColors`, `DarkColors` і `AppTheme`, плюс тимчасовий тест, що рендерить усі значки й заголовок шрифтом Geologica. `./gradlew :ui:jvmTest`: 54 тести, 41 пройдено, 13 упало.

- Пройшли: тимчасовий тест ресурсів (усі вектори `drawable/`, 60 нових серед них, і Geologica вантажаться в Compose), `StringResourcesTest` (ключі й плейсхолдери трьох мов, множина), навігація, списки, Quick Add, свайпи, Undo.
- 11 скріншотів Roborazzi відрізняються від еталонів — очікувано: тема інша (README §9 п. 4, PR 0 крок 8).
- 2 тести деталей (`blankNameIsRefused`, `timeInTheDstGapOffersChoices`) упали, бо змінились рядки за ADR-028: `error_blank_content` тепер бере попередню назву (`%1$s`), а `task_time_gap` — два часи (`%1$s`, `%2$s`). Код деталей треба оновити разом із цими рядками (PR 3b), або класти ці два рядки в PR 3b, а не в PR 0.

## 8. Розбіжності між артбордами й каталогом

Усе, що знайшлося під час збирання й перекладу, виправлено 24.12 на 42 артбордах (у гілці й на канвасі, `audit.js` без нових зауважень, PNG у `screens/` оновлено). Каталог рядків і артборди тепер кажуть те саме.

| Що було | Що стало | Артборди | Чому |
| --- | --- | --- | --- |
| TalkBack «Закрити Quick Add», «Quick Add» | «Закрити швидке додавання», «Швидке додавання» | QuickAdd (і темна, порожня), F2QuickAdd*, F2ShareSingle, F2WideQuickAdd, F3QuickAddReminder, F6bSlotAdd | ADR-018 |
| «Повернути «Узяти направлення»» | «… у невиконані» | FlowSubtasks, F1bDetail (і темна), F1bLinkConfirm | ADR-028 |
| «28 листоп.», «30 листоп.» | «28 лист.», «30 лист.» | FlowRestoreDone, F6cHistory, F6cComments | `month_11` у коді |
| «6 задач · 2 виконані» | «6 задач · виконано 2» | StateCompleted | один вираз на весь застосунок (`done_count`); `completed_count` прибрано |
| «Задачі перейдуть у кошик» | «Задачі буде видалено» | FlowProjectDelete | рішення власника 19.12: кошика в Ф1a немає |
| «Вчора, пт 4 груд.» | «Учора, пт 4 груд.» | F1bDone | як `date_yesterday` |
| «Попередній перегляд» | «Превʼю» | F2Multiline (TalkBack), F9FilterAutocomplete | як `preview_a11y` |
| «Після N» | «Після N разів» | F2WideRepeat | як F2RepeatPicker |
| «Зараз підійде 2 задачі» | «Зараз підійдуть 2 задачі» | F6aImportReview | узгодження з числом |
| «34 відсотків», «33 відсотків», «3 відсотків» | «34 відсотки», «33 відсотки», «3 відсотки» | F81SubsSummary (TalkBack) | узгодження з числом |
| «Що зробити?» у Швидкому додаванні | «Нова задача» | F6bSlotAdd | як `new_task_hint` (Ф1a) |
| «Odebrane», «Dzisiaj» | «Skrzynka», «Dziś» | F81Pl200 | ADR-025 і каталог Ф1a; найдовшим став «Płatności», 67,5 dp зі слота 70,4 dp |
| «На завтра» у сповіщенні | «Завтра» | F3Notifications (і темна), F5ReminderOtherPhone, F8Notification | як `notification_tomorrow` (Ф1a) |
| «Відкласти 1 год» | «Відкласти на 1 год» | F8Notification | як `notification_snooze_hour` (Ф1a) |
| TalkBack «… 7 груд.. Змінити» | «… понеділок, 7 грудня. Змінити» | 11 артбордів Ф1b, Ф3, Ф6a, Ф9 | подвійна крапка; див. §6 |
| кнопка «⌫» без назви | TalkBack «Стерти цифру» | F9Lock | у кнопки має бути назва |

Лишено як є: «Лишаються в Todoist» на `FlowImportPreview` і `FlowImportDone` — це опис до перенесення за ADR-015, а не назва відкладених («Ще в Todoist», ADR-028). ADR-027 п. 8 згадував «Odebrane» (4,28) як найдовший польський підпис; ADR-034 уточнив: найдовший — «Płatności», висновок ADR-027 (усі мови ростуть до 16 sp) той самий.

## 9. Пізніші фази: Ф1b–Ф9 і Ф8.1

Усі 165 артбордів пізніших фаз підготовлено так само, як Ф1a, крім покрокового розкладу по PR: планів цих фаз ще немає (є лише `docs/plans/F8_1_PLAN.md`). Що є для кожної фази:

| Фаза | Артбордів | Рішення (`design/README.md`) | Тексти й каталог |
| --- | --- | --- | --- |
| Ф1b | 31 | §8з, §8к | `strings/phases/f1b.md`, `f1b.tsv` |
| Ф2 | 24 | §8и | `strings/phases/f2.md`, `f2.tsv` |
| Ф3 | 16 | §8і | `strings/phases/f3.md`, `f3.tsv` |
| Ф4 | 7 | §8ї | `strings/phases/f4.md`, `f4.tsv` |
| Ф5a і Ф5b | 9 | §8о | `strings/phases/f5.md`, `f5.tsv` |
| Ф5.1 | 6 | §8о | `strings/phases/f51.md`, `f51.tsv` |
| Ф6a | 10 | §8й | `strings/phases/f6a.md`, `f6a.tsv` |
| Ф6b | 15 | §8л | `strings/phases/f6b.md`, `f6b.tsv` |
| Ф6c | 9 | §8к | `strings/phases/f6c.md`, `f6c.tsv` |
| Ф7 | 7 | §8м | `strings/phases/f7.md`, `f7.tsv` |
| Ф8 | 8 | §8н | `strings/phases/f8.md`, `f8.tsv` |
| Ф8.1 | 12 | §8щ, план `docs/plans/F8_1_PLAN.md` | `strings/phases/f81.md`, `f81.tsv` |
| Ф9 | 11 | §8п | `strings/phases/f9.md`, `f9.tsv` |

- **Еталони:** PNG кожного артборда в `screens/`; у `BOARDS.md` біля кожного — розмір, ADR, що його згадують, і нотатка про поведінку з `design/README.md` §10.
- **Значки:** 103 вектори в `icons/later/`, тими самими правилами, що й для Ф1a.
- **Тексти:** 2 274 рядки uk з артбордів у `strings/phases/<фаза>.md`, по фазі й артборду, разом із прикладами даних. Рядок, що вже є в каталозі Ф1a, позначено ключем.
- **Каталоги рядків:** `strings/phases/<фаза>.tsv`, 1 002 ключі з en і pl (Ф1b 152, Ф2 132, Ф3 81, Ф4 34, Ф5a і Ф5b 77, Ф5.1 66, Ф6a 85, Ф6b 56, Ф6c 81, Ф7 34, Ф8 24, Ф8.1 102, Ф9 78). Макети пізніших фаз перед стартом звіряються з тодішньою специфікацією (README §9 п. 5), тож каталог фази на її старті теж звіряють і доповнюють.
- **Тема:** `Theme.kt` уже має ролі пізніших фаз (`ProjectColor` для проєктів і міток зі світлими й темними контейнерами, `warning*`); нових токенів ці фази не потребують (ADR-017).

## 10. Ліцензії файлів пакета

- Geologica — SIL Open Font License 1.1, текст у `fonts/OFL-Geologica.txt` (Reserved Font Name не задано, тож змінений екземпляр може зватися Geologica).
- Material Symbols — Apache License 2.0 (google/material-design-icons).
- Знак To-do, тема й тексти — власні.
