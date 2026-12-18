# ADR-028: одна назва «To-do», словник термінів і тексти помилок за аудитом UX-текстів

- **Статус:** Accepted (власник прийняв 18 грудня 2026 року: «"To-do" скрізь + усі правки», «зробити всі правки»)
- **Дата:** 18 грудня 2026 року
- **Власник рішення:** власник проєкту
- **Стосується:** `design/README.md` §5 (нове правило 24 — словник), розділ 3, §9; `docs/UX_SPEC.md` §3.1, §3.2, §10 (нагадування); `docs/plans/F1A_PLAN.md` PR 9; рядки інтерфейсу `ui/src/commonMain/composeResources/values*/strings.xml` і `androidApp/src/main/res/values/strings.xml` (під час перенесення); уточнює ADR-008 (тексти помилок бази), ADR-015 і ADR-022 (назва рядка відкладених повторів)
- **Джерело:** аудит UX-текстів скілом `design-skills:ux-writing`, знахідки Т1–Т15: 117 рядків `main` (uk, en, pl) і тексти 236 артбордів `docs/design-f1a` на `5d4f4ef`. Claude Doc «UX-тексти Ф1a: аудит рядків коду й макетів»

## Контекст

- **Т1.** Застосунок мав дві назви. `app_name` Android і `<title>` Web — «Задачі» (без перекладу en/pl), вікно Desktop і ~25 артбордів — «To-do» (сповіщення, системний запит дозволу, ярлик, трей, тека копій). Системний запит дозволу на сповіщення й заголовок сповіщення беруть назву з маніфесту ([Android: Notifications](https://developer.android.com/design/ui/mobile/guides/home-screen/notifications)), тож `ReminderNotifAsk` і `ReminderNotification` не відтворити, поки назви різні.
- **Т2.** У `error_not_saved`, `database_unavailable`, `about_failed`, `snackbar_undo_failed` підставляється `e.message` — англійський текст винятку SQLite чи Kotlin посеред українського речення. [NN/g](https://www.nngroup.com/articles/error-message-guidelines/): технічні коди — лише для діагностики, повідомлення має пропонувати, як виправити.
- **Т3.** «Очікують синхронізації: N» видно на «Вхідних» завжди, хоча синхронізації в Ф1a немає (Ф5a). Макет «Вхідних» має підзаголовок «N задач».
- **Т4.** Підтвердження в snackbar мали 7 форм: «Виконано: X», «Задачу виконано», ««X» повернуто», «X оплачено», «3 задачі перенесено в «Дім»», «Видалено 3 задачі», ««X» → нд, 6 груд. 11:00»; у коді ще «У кошику: X». Material: одна дія — одне слово скрізь ([Writing](https://m1.material.io/style/writing.html)).
- **Т5.** Одна дія мала три написи: «Експортувати», «Експортувати копію», «Експортувати резервну копію».
- **Т6.** pl-дедлайн у коді — «Termin», а в Todoist pl «termin» — це звичайна дата задачі, дедлайн — «termin ostateczny» ([Todoist pl](https://www.todoist.com/pl/help/todoist/features/introduction-to-deadlines-in-todoist-uMqbSLM6U)).
- **Т7–Т12.** pl «Ukończ» у коді проти «Wykonaj» на `StatePl200`; кнопка «OK» у листі дати замість «Готово» (ADR-008); pl «Dzisiaj» поруч із «Dziś»; «Оберіть» (3 рази) поруч із «Виберіть» (20+); «до невиконаних» поруч із «у невиконані», а в коді просто «Повернути «X»»; uk «Більше» замість «Більше дій».
- **Т13.** Жаргон на екранах помилок: «Оновлення схеми відкотилось…», «Схема новіша за застосунок. Файл має схему 9, застосунок читає до 8», «Бракує місця · назва задачі».
- **Т14.** «Дозвіл на точні будильники» — такого напису в системі немає; сторінка спеціального доступу зветься «Alarms & reminders» ([Android: Schedule alarms](https://developer.android.com/training/scheduling/alarms)).
- **Т15.** Те саме мало дві назви: «Лишилися в Todoist» («Огляд») і «Повтори поки в Todoist» («Сьогодні»).

## Рішення

1. **Назва (Т1).** Застосунок зветься «To-do» на всіх платформах і в усіх мовах: `app_name` Android, `<title>` Web, вікно й трей Desktop, тека копій. Макети вже так.
2. **Словник (Т5–Т12, Т15).** Таблиця в `design/README.md` §5 п. 24: одне поняття — одне слово в uk, en і pl. Нові артборди й рядки звіряються з нею.
3. **Snackbar (Т4).** Одна задача — «[Дія]: [назва]»: «Виконано: …», «Видалено: …», «Повернуто: …», «Дату змінено: …», «Перенесено в «Дім»: …», «Оплачено: …». Кілька — «[Дія] N задач»: «Видалено 3 задачі», «Перенесено 3 задачі в «Дім»». Видалення в snackbar — «Видалено», бо кнопка «Видалити»; кошик видно з Ф1b.
4. **Помилки (Т2, Т13).** Виняток зводиться до відомої причини (бракує місця, базу заблоковано, базу пошкоджено, інше), для кожної — рядок у трьох мовах і дія. Сирий текст винятку — лише в «Технічних деталях» з «Скопіювати». Тексти на `StateDbError`, `StateImportReport`, `StateLongTitle` — без слова «схема».
5. **Синхронізація (Т3).** До Ф5a лічильник outbox лише в «Про застосунок»; «Вхідні» показують «N задач».
6. **Системний доступ (Т14).** Текст називає сторінку так, як її підписує система мовою телефона: «Будильники й нагадування» (uk-переклад звірити на пристрої під час перенесення). Кнопка — «Надати доступ», бо це спеціальний доступ, а не запит дозволу.
7. **Відкладені повтори (Т15).** Рядок в «Огляді» й заголовок екрана — «Ще в Todoist» з підписом «23 повторювані задачі»; на «Сьогодні» — «Ще в Todoist: 23 повторювані задачі».

### Рядки інтерфейсу

| Ключ | uk | en | pl |
| --- | --- | --- | --- |
| `app_name` (Android, усі мови) | To-do | To-do | To-do |
| `snackbar_undo` | Відмінити | Undo | Cofnij |
| `ok` → `done` | Готово | Done | Gotowe |
| `more_options` | Більше дій | More options | Więcej opcji |
| `snackbar_binned` → `snackbar_deleted` | Видалено: %1$s | Deleted: %1$s | Usunięto: %1$s |
| `error_blank_content` | Задачі потрібна назва. Попередню назву «%1$s» буде повернено. | A task needs a name. “%1$s” will be restored. | Zadanie musi mieć nazwę. Przywrócimy „%1$s”. |
| `task_time_gap` | Такого часу цього дня немає: о %1$s годинник переводять на %2$s. Час не збережено. Виберіть інший: | This time doesn't exist that day: clocks go from %1$s to %2$s. Time not saved. Choose another: | Tej godziny tego dnia nie ma: o %1$s zegary przestawia się na %2$s. Godziny nie zapisano. Wybierz inną: |
| `empty_inbox` | Задач поки немає. Дату, проєкт і пріоритет можна писати просто в назві — торкніться прикладу, щоб спробувати: | No tasks yet. You can type the date, project and priority right in the name. Tap an example to try: | Nie ma jeszcze zadań. Datę, projekt i priorytet możesz wpisać w nazwie. Dotknij przykładu, aby spróbować: |
| `empty_inbox_hint` | прибрати | прибрати | прибрати |
| `inbox_count` (plurals, замість `pending_sync` на «Вхідних») | %1$d задача / задачі / задач | %1$d task / tasks | %1$d zadanie / zadania / zadań |
| `uncomplete_task` | Повернути «%1$s» у невиконані | Reopen “%1$s” | Przywróć „%1$s” do nieukończonych |
| `quick_add_for_date` | На %1$s (дата через `date_day_month`) | For %1$s | Na %1$s |
| `task_deadline`, `deadline_label` | Дедлайн: %1$s | Deadline: %1$s | Termin ostateczny: %1$s |
| `task_add_deadline` / `task_remove_deadline` | Додати / Прибрати дедлайн | Add / Remove deadline | Dodaj / Usuń termin ostateczny |
| `schedule_today` | Сьогодні | Today | Dziś |
| `error_reason_no_space` | На телефоні бракує місця | Not enough storage on this device | Za mało miejsca w telefonie |
| `error_reason_locked` | Базу зайнято іншим процесом. Спробуйте ще раз. | The database is busy. Try again. | Baza jest zajęta. Spróbuj ponownie. |
| `error_not_saved` | Зміну не збережено. %1$s | Couldn't save the change. %1$s | Nie zapisano zmiany. %1$s |
| `database_unavailable` | Базу даних не вдалося відкрити. Ваші задачі не змінено. | Couldn't open the database. Your tasks weren't changed. | Nie udało się otworzyć bazy. Twoje zadania się nie zmieniły. |
| `deferred_todoist` (ADR-022) | Ще в Todoist: %1$d повторювана задача / повторювані задачі / повторюваних задач | Still in Todoist: %1$d recurring task / tasks | Nadal w Todoist: %1$d zadanie cykliczne / zadania cykliczne / zadań cyklicznych |
| `exact_alarm_hint` | Без доступу «Будильники й нагадування» Android може надсилати нагадування із запізненням до 10 хвилин. | Without “Alarms & reminders” access, Android may deliver reminders up to 10 minutes late. | Bez dostępu „Alarmy i przypomnienia” Android może wysyłać przypomnienia nawet 10 minut później. |
| `exact_alarm_grant` | Надати доступ | Grant access | Przyznaj dostęp |
| `export_backup` | Експортувати копію | Export backup | Eksportuj kopię |

У `error_not_saved` `%1$s` — один із рядків `error_reason_*`, не текст винятку.

## Розглянуті варіанти

- **Назва «Задачі» / «Tasks» / «Zadania».** Відхилено власником: треба перекладати назву, міняти ~25 артбордів, а в списку застосунків загальне слово губиться.
- **Показувати текст винятку, але англійською окремим рядком.** Відхилено: людина однаково не знає, що робити; діагностиці досить «Технічних деталей».
- **pl «Termin» для дедлайну, «Data» для дати.** Відхилено: людина з Todoist pl читає «Termin» як дату задачі.

## Наслідки

- Канвас: змінено 24 артборди (усього 236): `Browse`, `StateBackupDue`, `F2Deferred`, `F2ImportDone`, `F2ImportScript`, `FlowTodoistDeferred`, `TodayDeferred`, `TodayDeferredDone`, `F1bBulkUndo`, `F1bDone`, `F81SubsPaid`, `F6bTrayDrop`, `Motion`, `StateDbError`, `StatePl200`, `F8Settings`, `F9Conflicts`, `StateInvalidInput`, `StateSwipe`, `StateImportReport`, `StateLongTitle`, `ReminderNoExact`, `F3ExactRevoked`, `F3ExactRevokedDark`.
- Перенесення в код: рядки з таблиці вище в трьох мовах; `app_name` і `<title>` Web — «To-do»; винятки репозиторію зводяться до `ErrorReason` у `ui`, сирий текст — у «Технічних деталях»; `pending_sync` лише в «Про застосунок».
- Скріншот-тести: «Вхідні» без рядка синхронізації; snackbar-и за новою схемою.

## Критерії перевірки

- Назва застосунку однакова в лаунчері, системному запиті дозволу, сповіщенні, вкладці браузера й вікні Desktop.
- Жоден рядок інтерфейсу не містить тексту винятку поза «Технічними деталями».
- `grep` по артбордах і `strings.xml` не знаходить «Оберіть», «до невиконаних», «Лишилися в Todoist», «Повтори поки», «Wykonaj», «Dzisiaj», а pl-дедлайн — лише «Termin ostateczny».
- Усі snackbar-и підтвердження мають форму «[Дія]: [назва]» або «[Дія] N задач».
