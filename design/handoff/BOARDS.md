# Артборди: що до якого PR

Згенеровано з `design/canvas/project/canvas.json`. Назва — як на канвасі; PNG — еталон у `screens/` (усі 241 артборд, 1×, 256 кольорів: кольори брати з `Theme.kt`, не з PNG).

## Ф1a — по PR плану `docs/plans/F1A_PLAN.md`

### PR 0 · Тема й ресурси

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `TodayDark.dc.html` | Сьогодні · темна | 390 × 844 | [PNG](screens/TodayDark.png) |
| `QuickAddDark.dc.html` | Quick Add · темна | 390 × 400 | [PNG](screens/QuickAddDark.png) |
| `Tokens.dc.html` | Токени | 1280 × 1600 | [PNG](screens/Tokens.png) |
| `TokensStates.dc.html` | Стани взаємодії | 1280 × 760 | [PNG](screens/TokensStates.png) |
| `TokensColors.dc.html` | Кольори поза Material 3 | 1280 × 1230 | [PNG](screens/TokensColors.png) |
| `Motion.dc.html` | Рух і виконання | 1280 × 2960 | [PNG](screens/Motion.png) |
| `TokensBrand.dc.html` | Знак To-do | 1280 × 1500 | [PNG](screens/TokensBrand.png) |
| `StatePl200.dc.html` | Польська · шрифт 200 % | 390 × 844 | [PNG](screens/StatePl200.png) |

### PR 1 · Каркас екранів

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `StateSkeleton.dc.html` | Сьогодні · завантаження | 390 × 844 | [PNG](screens/StateSkeleton.png) |
| `StateDbError.dc.html` | Помилка відкриття бази | 390 × 844 | [PNG](screens/StateDbError.png) |
| `WideExpanded.dc.html` | Широкий екран · список і деталі | 1280 × 800 | [PNG](screens/WideExpanded.png) |
| `WideMedium.dc.html` | Планшет · деталі поверх списку | 720 × 1024 | [PNG](screens/WideMedium.png) |
| `WideNotesEmpty.dc.html` | Широкий екран · порожній опис | 1280 × 800 | [PNG](screens/WideNotesEmpty.png) |
| `WideLarge.dc.html` | Широкий · large (1200–1599) | 1440 × 900 | [PNG](screens/WideLarge.png) |
| `WideXL.dc.html` | Широкий · extra-large (від 1600) | 1920 × 1080 | [PNG](screens/WideXL.png) |
| `StateLowSpace.dc.html` | Бракує місця для оновлення | 390 × 844 | [PNG](screens/StateLowSpace.png) |
| `StateDbCorrupt.dc.html` | База пошкоджена | 390 × 844 | [PNG](screens/StateDbCorrupt.png) |
| `WebOtherTab.dc.html` | Web · відкрито в іншій вкладці | 1280 × 800 | [PNG](screens/WebOtherTab.png) |
| `WebNoWebGL.dc.html` | Web · немає WebGL 2 | 1280 × 800 | [PNG](screens/WebNoWebGL.png) |
| `WebNoStorage.dc.html` | Web · сховище недоступне | 1280 × 800 | [PNG](screens/WebNoStorage.png) |
| `WebPersistHint.dc.html` | Web · підказка про постійне сховище | 1280 × 800 | [PNG](screens/WebPersistHint.png) |
| `WebPersistGranted.dc.html` | Web · сховище закріплено | 1280 × 800 | [PNG](screens/WebPersistGranted.png) |
| `WebPersistDenied.dc.html` | Web · відмова в постійному сховищі | 1280 × 800 | [PNG](screens/WebPersistDenied.png) |
| `HomeShortcut.dc.html` | Ярлик і віджет «Нова задача» | 390 × 844 | [PNG](screens/HomeShortcut.png) |

### PR 3a · Списки

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `Main.dc.html` | Сьогодні | 390 × 844 | [PNG](screens/Main.png) |
| `Inbox.dc.html` | Вхідні | 390 × 844 | [PNG](screens/Inbox.png) |
| `Upcoming.dc.html` | Майбутні | 390 × 844 | [PNG](screens/Upcoming.png) |
| `Browse.dc.html` | Огляд | 390 × 844 | [PNG](screens/Browse.png) |
| `StateEmpty.dc.html` | Вхідні · порожньо | 390 × 844 | [PNG](screens/StateEmpty.png) |
| `StateLongTitle.dc.html` | Довга назва й помилка збереження | 390 × 844 | [PNG](screens/StateLongTitle.png) |
| `StateCompleted.dc.html` | Вхідні · показано виконані | 390 × 844 | [PNG](screens/StateCompleted.png) |
| `StateTodayDone.dc.html` | Сьогодні · усе виконано | 390 × 844 | [PNG](screens/StateTodayDone.png) |
| `StateUpcomingEmpty.dc.html` | Майбутні · порожньо | 390 × 844 | [PNG](screens/StateUpcomingEmpty.png) |
| `UpcomingShifted.dc.html` | Майбутні · гортнуто вперед | 390 × 844 | [PNG](screens/UpcomingShifted.png) |
| `Settings.dc.html` | Налаштування | 390 × 844 | [PNG](screens/Settings.png) |
| `StateUndoMerged.dc.html` | Сьогодні · три виконання підряд, одне «Відмінити» | 390 × 844 | [PNG](screens/StateUndoMerged.png) |
| `StateRescheduled.dc.html` | Майбутні · задачу перенесено на інший день | 390 × 844 | [PNG](screens/StateRescheduled.png) |

### PR 3b · Деталі, дата, свайпи

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `TaskDetail.dc.html` | Деталі задачі | 390 × 844 | [PNG](screens/TaskDetail.png) |
| `StateSwipe.dc.html` | Жести й виконання | 390 × 844 | [PNG](screens/StateSwipe.png) |
| `StateDetailEmpty.dc.html` | Деталі · поля не задано | 390 × 844 | [PNG](screens/StateDetailEmpty.png) |
| `StateDatePicker.dc.html` | Вибір дати | 390 × 844 | [PNG](screens/StateDatePicker.png) |
| `StateProjectPicker.dc.html` | Вибір проєкту | 390 × 844 | [PNG](screens/StateProjectPicker.png) |
| `StateInvalidInput.dc.html` | Деталі · помилки введення | 390 × 844 | [PNG](screens/StateInvalidInput.png) |
| `StateMoveMenu.dc.html` | Деталі · перемістити вгору / вниз | 390 × 844 | [PNG](screens/StateMoveMenu.png) |
| `FlowMoveAll.dc.html` | Перенести всі | 390 × 844 | [PNG](screens/FlowMoveAll.png) |
| `WideCompleted.dc.html` | Широкий екран · виконано задачу з панелі | 1280 × 800 | [PNG](screens/WideCompleted.png) |

### PR 4 · Підзадачі

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `FlowSubtasks.dc.html` | Підзадачі в деталях | 390 × 844 | [PNG](screens/FlowSubtasks.png) |
| `FlowSubtaskMenu.dc.html` | Підзадача · меню | 390 × 844 | [PNG](screens/FlowSubtaskMenu.png) |
| `FlowDeleteParent.dc.html` | Видалити з підзадачами | 390 × 844 | [PNG](screens/FlowDeleteParent.png) |

### PR 5 · Проєкти

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `FlowProjectNew.dc.html` | Новий проєкт | 390 × 844 | [PNG](screens/FlowProjectNew.png) |
| `FlowProjectDelete.dc.html` | Видалити проєкт | 390 × 844 | [PNG](screens/FlowProjectDelete.png) |

### PR 6 · Базовий Quick Add

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `QuickAdd.dc.html` | Quick Add | 390 × 400 | [PNG](screens/QuickAdd.png) |
| `QuickAddEmpty.dc.html` | Quick Add · порожньо | 390 × 400 | [PNG](screens/QuickAddEmpty.png) |

### PR 7 · Авто-нагадування

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `ReminderNoExact.dc.html` | Нагадування · немає точного дозволу | 390 × 844 | [PNG](screens/ReminderNoExact.png) |
| `ReminderNotifAsk.dc.html` | Нагадування · запит сповіщень | 390 × 844 | [PNG](screens/ReminderNotifAsk.png) |
| `ReminderNotifDenied.dc.html` | Нагадування · сповіщення вимкнено | 390 × 844 | [PNG](screens/ReminderNotifDenied.png) |
| `ReminderNotification.dc.html` | Нагадування · сповіщення | 390 × 844 | [PNG](screens/ReminderNotification.png) |
| `ReminderWeb.dc.html` | Нагадування · Web і Desktop | 1280 × 800 | [PNG](screens/ReminderWeb.png) |
| `SettingsXiaomi.dc.html` | Налаштування · Xiaomi | 390 × 844 | [PNG](screens/SettingsXiaomi.png) |
| `ReminderNotificationActed.dc.html` | Нагадування · сповіщення після дії | 390 × 844 | [PNG](screens/ReminderNotificationActed.png) |

### PR 8 · Backup і restore

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `StateImportReport.dc.html` | Звіт невдалого відновлення | 390 × 844 | [PNG](screens/StateImportReport.png) |
| `FlowBackup.dc.html` | Резервна копія | 390 × 844 | [PNG](screens/FlowBackup.png) |
| `FlowRestorePreview.dc.html` | Перевірка копії | 390 × 844 | [PNG](screens/FlowRestorePreview.png) |
| `FlowRestoreDone.dc.html` | Відновлено | 390 × 844 | [PNG](screens/FlowRestoreDone.png) |
| `FlowClearData.dc.html` | Видалити всі дані | 390 × 844 | [PNG](screens/FlowClearData.png) |
| `StateBackupDue.dc.html` | Огляд · давня резервна копія | 390 × 844 | [PNG](screens/StateBackupDue.png) |
| `FlowRestoreBusy.dc.html` | Відновлення триває | 390 × 844 | [PNG](screens/FlowRestoreBusy.png) |

### PR 9 · Імпорт із Todoist

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `StateFirstRun.dc.html` | Сьогодні · перший запуск | 390 × 844 | [PNG](screens/StateFirstRun.png) |
| `FlowImportPreview.dc.html` | Перевірка файлу з Todoist | 390 × 844 | [PNG](screens/FlowImportPreview.png) |
| `FlowImportDone.dc.html` | Перенесено з Todoist | 390 × 844 | [PNG](screens/FlowImportDone.png) |
| `FlowTodoistDeferred.dc.html` | Лишилися в Todoist | 390 × 844 | [PNG](screens/FlowTodoistDeferred.png) |
| `ImportScript.dc.html` | Скрипт перенесення · звіт | 1280 × 800 | [PNG](screens/ImportScript.png) |
| `TodayDeferred.dc.html` | Сьогодні · повтори ще в Todoist (Ф1a–Ф2) | 390 × 844 | [PNG](screens/TodayDeferred.png) |
| `TodayDeferredDone.dc.html` | Сьогодні · усе виконано, повтори ще в Todoist | 390 × 844 | [PNG](screens/TodayDeferredDone.png) |

### PR 10 · Реліз і приймання

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `MetricsScript.dc.html` | Скрипт тижневих метрик · звіт | 1280 × 800 | [PNG](screens/MetricsScript.png) |

### Ф1b (перетягування)

| Артборд | Що на ньому | Розмір | Еталон |
| --- | --- | --- | --- |
| `StateDrag.dc.html` | Вхідні · перетягування | 390 × 844 | [PNG](screens/StateDrag.png) |

## Пізніші фази

Макети всіх фаз готові й погоджені (рішення — у розділах `design/README.md`, названих біля кожної фази). Перед стартом фази їх звіряють із тодішньою специфікацією; тексти кожного артборда — у `strings/phases/`. ADR у таблиці — ті, що згадують артборд за назвою; нотатка — поведінка з `design/README.md` §10.

### Ф1b · Проєкти з секціями, мітки й злиття, масові дії, тривалість, пошук, кошик, безпечні посилання; «Виконані» й щоденна автокопія (ADR-016)

Рішення: `design/README.md` §8з, 8к. ADR: ADR-016, ADR-017, ADR-018. Тексти: [`strings/phases/f1b.md`](strings/phases/f1b.md). Артбордів: 31.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F1bProject.dc.html` | Проєкт із секціями | 390 × 844 | — | — | [PNG](screens/F1bProject.png) |
| `F1bSectionMenu.dc.html` | Меню секції | 390 × 844 | — | — | [PNG](screens/F1bSectionMenu.png) |
| `F1bSectionDelete.dc.html` | Видалення секції | 390 × 844 | — | — | [PNG](screens/F1bSectionDelete.png) |
| `F1bViewOptions.dc.html` | Вигляд проєкту | 390 × 844 | — | — | [PNG](screens/F1bViewOptions.png) |
| `F1bBrowse.dc.html` | Огляд · Ф1b | 390 × 844 | ADR-019, ADR-030 | — | [PNG](screens/F1bBrowse.png) |
| `F1bLabels.dc.html` | Мітки | 390 × 844 | — | — | [PNG](screens/F1bLabels.png) |
| `F1bLabelMerge.dc.html` | Об’єднання міток | 390 × 844 | ADR-024 | — | [PNG](screens/F1bLabelMerge.png) |
| `F1bLabelPicker.dc.html` | Вибір міток | 390 × 844 | — | — | [PNG](screens/F1bLabelPicker.png) |
| `F1bLabel.dc.html` | Мітка | 390 × 844 | — | Мітку цього екрана в рядках не повторюємо; інші мітки видно. Нова задача отримає «терміново». | [PNG](screens/F1bLabel.png) |
| `F1bDetail.dc.html` | Деталі · Ф1b | 390 × 844 | ADR-031 | — | [PNG](screens/F1bDetail.png) |
| `F1bDuration.dc.html` | Тривалість | 390 × 844 | — | — | [PNG](screens/F1bDuration.png) |
| `F1bLinkConfirm.dc.html` | Відкрити посилання | 390 × 844 | — | — | [PNG](screens/F1bLinkConfirm.png) |
| `F1bBulk.dc.html` | Масовий вибір | 390 × 844 | — | Довгий дотик до рядка вмикає вибір; той самий режим — пункт «Вибрати» в меню екрана. «Назад» виходить без змін. | [PNG](screens/F1bBulk.png) |
| `F1bBulkMore.dc.html` | Масовий вибір · ще | 390 × 844 | — | — | [PNG](screens/F1bBulkMore.png) |
| `F1bBulkConfirm.dc.html` | Масова дія · підтвердження | 390 × 844 | — | — | [PNG](screens/F1bBulkConfirm.png) |
| `F1bBulkUndo.dc.html` | Масова дія · Відмінити | 390 × 844 | ADR-028 | — | [PNG](screens/F1bBulkUndo.png) |
| `F1bSearch.dc.html` | Пошук | 390 × 844 | — | «Сплатити комуналку» знайдено в секції «Рахунки». Шукає в назві, описі, проєктах, секціях і мітках, без мережі. Регістр і апостроф не важать. | [PNG](screens/F1bSearch.png) |
| `F1bSearchEmpty.dc.html` | Пошук · нічого | 390 × 844 | — | — | [PNG](screens/F1bSearchEmpty.png) |
| `F1bTrash.dc.html` | Кошик | 390 × 844 | — | — | [PNG](screens/F1bTrash.png) |
| `F1bTrashEmpty.dc.html` | Очистити кошик | 390 × 844 | ADR-024 | — | [PNG](screens/F1bTrashEmpty.png) |
| `F1bSearchStart.dc.html` | Пошук · до введення | 390 × 844 | ADR-020 | — | [PNG](screens/F1bSearchStart.png) |
| `F1bProjectDark.dc.html` | Проєкт із секціями · темна | 390 × 844 | — | — | [PNG](screens/F1bProjectDark.png) |
| `F1bDetailDark.dc.html` | Деталі · Ф1b · темна | 390 × 844 | — | — | [PNG](screens/F1bDetailDark.png) |
| `F1bBulkDark.dc.html` | Масовий вибір · темна | 390 × 844 | — | Довгий дотик до рядка вмикає вибір; той самий режим — пункт «Вибрати» в меню екрана. «Назад» виходить без змін. | [PNG](screens/F1bBulkDark.png) |
| `F1bSearchDark.dc.html` | Пошук · темна | 390 × 844 | — | «Сплатити комуналку» знайдено в секції «Рахунки». Шукає в назві, описі, проєктах, секціях і мітках, без мережі. Регістр і апостроф не важать. | [PNG](screens/F1bSearchDark.png) |
| `F1bLabelsDark.dc.html` | Мітки · темна | 390 × 844 | — | — | [PNG](screens/F1bLabelsDark.png) |
| `F1bTrashDark.dc.html` | Кошик · темна | 390 × 844 | — | — | [PNG](screens/F1bTrashDark.png) |
| `F1bWideProject.dc.html` | Проєкт · широкий екран | 1280 × 800 | — | — | [PNG](screens/F1bWideProject.png) |
| `F1bWideSearch.dc.html` | Пошук · широкий екран | 1280 × 800 | — | — | [PNG](screens/F1bWideSearch.png) |
| `F1bDone.dc.html` | Виконані (Ф1b, ADR-016) | 390 × 844 | ADR-028 | — | [PNG](screens/F1bDone.png) |
| `F1bAutoBackup.dc.html` | Автоматична копія (Ф1b, ADR-016) | 390 × 844 | ADR-022 | — | [PNG](screens/F1bAutoBackup.png) |

### Ф2 · Повний Quick Add, «Поділитися», повтори, доімпорт повторів із Todoist

Рішення: `design/README.md` §8и. ADR: ADR-017, ADR-021. Тексти: [`strings/phases/f2.md`](strings/phases/f2.md). Артбордів: 24.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F2QuickAddFull.dc.html` | Quick Add · повний синтаксис | 390 × 844 | — | — | [PNG](screens/F2QuickAddFull.png) |
| `F2QuickAddAmbiguous.dc.html` | Quick Add · неоднозначне | 390 × 844 | — | Поки вибір не зроблено, «Додати» неактивна, а слова лишаються в полі підсвіченими. Вибір запам’ятовується для «03.04»-подібних дат. | [PNG](screens/F2QuickAddAmbiguous.png) |
| `F2QuickAddText.dc.html` | Quick Add · текст і опис | 390 × 844 | — | — | [PNG](screens/F2QuickAddText.png) |
| `F2QuickAddRepeat.dc.html` | Quick Add · повтор | 390 × 844 | — | — | [PNG](screens/F2QuickAddRepeat.png) |
| `F2Multiline.dc.html` | Багаторядкове вставлення | 390 × 844 | — | Кожна задача — окрема операція, але «Відмінити» прибирає всі 5 разом. Без вибору нічого не створюється. | [PNG](screens/F2Multiline.png) |
| `F2QuickAddSettings.dc.html` | Налаштування Quick Add | 390 × 844 | — | — | [PNG](screens/F2QuickAddSettings.png) |
| `F2ShareSingle.dc.html` | Поділитися · одне посилання | 390 × 844 | — | — | [PNG](screens/F2ShareSingle.png) |
| `F2ShareMultiple.dc.html` | Поділитися · кілька | 390 × 844 | — | — | [PNG](screens/F2ShareMultiple.png) |
| `F2RepeatPicker.dc.html` | Вибір повтору | 390 × 844 | — | — | [PNG](screens/F2RepeatPicker.png) |
| `F2RecurToday.dc.html` | Повтори на «Сьогодні» | 390 × 844 | — | Повтор у рядку мети — значок і правило коротко. «Розклад закінчився» з’являється, коли останню появу пропущено: задача лишається відкритою без дати. | [PNG](screens/F2RecurToday.png) |
| `F2RecurActions.dc.html` | Дії з повтором | 390 × 844 | ADR-024 | Пропуск і «Перенести лише цю» не створюють виконання; «Відмінити» в snackbar повертає саме цю появу (ADR-024). | [PNG](screens/F2RecurActions.png) |
| `F2RecurStop.dc.html` | Зупинити повтор | 390 × 844 | ADR-018 | — | [PNG](screens/F2RecurStop.png) |
| `F2QuickAddFullDark.dc.html` | Quick Add · усі токени · темна | 390 × 844 | — | — | [PNG](screens/F2QuickAddFullDark.png) |
| `F2QuickAddAmbiguousDark.dc.html` | Quick Add · неоднозначне · темна | 390 × 844 | — | Поки вибір не зроблено, «Додати» неактивна, а слова лишаються в полі підсвіченими. Вибір запам’ятовується для «03.04»-подібних дат. | [PNG](screens/F2QuickAddAmbiguousDark.png) |
| `F2RepeatPickerDark.dc.html` | Вибір повтору · темна | 390 × 844 | — | — | [PNG](screens/F2RepeatPickerDark.png) |
| `F2RecurTodayDark.dc.html` | Сьогодні з повторами · темна | 390 × 844 | — | Повтор у рядку мети — значок і правило коротко. «Розклад закінчився» з’являється, коли останню появу пропущено: задача лишається відкритою без дати. | [PNG](screens/F2RecurTodayDark.png) |
| `F2ShareMultipleDark.dc.html` | Поділитися кількома · темна | 390 × 844 | — | — | [PNG](screens/F2ShareMultipleDark.png) |
| `F2WideQuickAdd.dc.html` | Quick Add · широкий екран | 1280 × 800 | — | — | [PNG](screens/F2WideQuickAdd.png) |
| `F2WideRepeat.dc.html` | Вибір повтору · широкий екран | 1280 × 800 | — | Наступні появи показано, бо на широкому екрані є місце. Пропущена субота не зсуває наступні. | [PNG](screens/F2WideRepeat.png) |
| `F2Deferred.dc.html` | Ф2 · «Лишилися в Todoist» з доімпортом повторів | 390 × 844 | ADR-021, ADR-028 | — | [PNG](screens/F2Deferred.png) |
| `F2ImportScript.dc.html` | Ф2 · скрипт у режимі повторів · звіт | 1280 × 800 | ADR-021, ADR-028, ADR-032 | — | [PNG](screens/F2ImportScript.png) |
| `F2ImportPreview.dc.html` | Ф2 · перевірка файлу повторів | 390 × 844 | ADR-021 | — | [PNG](screens/F2ImportPreview.png) |
| `F2ImportDone.dc.html` | Ф2 · повтори додано | 390 × 844 | ADR-021, ADR-028 | — | [PNG](screens/F2ImportDone.png) |
| `F2NeedsReview.dc.html` | Ф2 · потрібно перевірити повтор | 390 × 844 | ADR-021 | — | [PNG](screens/F2NeedsReview.png) |

### Ф3 · Кілька нагадувань, повтор нагадування, сповіщення, доставка

Рішення: `design/README.md` §8і. ADR: ADR-017. Тексти: [`strings/phases/f3.md`](strings/phases/f3.md). Артбордів: 16.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F3Reminders.dc.html` | Кілька нагадувань | 390 × 844 | — | — | [PNG](screens/F3Reminders.png) |
| `F3ReminderAdd.dc.html` | Нове нагадування | 390 × 844 | — | — | [PNG](screens/F3ReminderAdd.png) |
| `F3ReminderDaily.dc.html` | Щоденне нагадування до виконання | 390 × 844 | — | — | [PNG](screens/F3ReminderDaily.png) |
| `F3ReminderRecurring.dc.html` | Нагадування в повторюваній задачі | 390 × 844 | — | — | [PNG](screens/F3ReminderRecurring.png) |
| `F3QuickAddReminder.dc.html` | Quick Add · нагадування з повтором | 390 × 844 | — | — | [PNG](screens/F3QuickAddReminder.png) |
| `F3Notifications.dc.html` | Сповіщення · дії | 390 × 844 | ADR-033 | «Відкласти на 1 год» переносить лише нагадування: дата задачі не змінюється. «На завтра» переносить саму задачу на завтра, зберігши час. Для щоденного нагадування «Виконати» зупиняє повтор. | [PNG](screens/F3Notifications.png) |
| `F3Snoozed.dc.html` | Відкладене нагадування | 390 × 844 | ADR-022 | — | [PNG](screens/F3Snoozed.png) |
| `F3Settings.dc.html` | Налаштування нагадувань | 390 × 844 | — | — | [PNG](screens/F3Settings.png) |
| `F3ExactRevoked.dc.html` | Точні будильники відкликано | 390 × 844 | ADR-028 | Банер з’являється на «Сьогодні», коли дозвіл відкликали, і зникає, щойно його надано. | [PNG](screens/F3ExactRevoked.png) |
| `F3StopRecur.dc.html` | Зупинити повтор · нагадування | 390 × 844 | ADR-018 | — | [PNG](screens/F3StopRecur.png) |
| `F3RemindersDark.dc.html` | Кілька нагадувань · темна | 390 × 844 | — | — | [PNG](screens/F3RemindersDark.png) |
| `F3ReminderRecurringDark.dc.html` | Нагадування в повторюваній задачі · темна | 390 × 844 | — | — | [PNG](screens/F3ReminderRecurringDark.png) |
| `F3NotificationsDark.dc.html` | Сповіщення · дії · темна | 390 × 844 | ADR-033 | «Відкласти на 1 год» переносить лише нагадування: дата задачі не змінюється. «На завтра» переносить саму задачу на завтра, зберігши час. Для щоденного нагадування «Виконати» зупиняє повтор. | [PNG](screens/F3NotificationsDark.png) |
| `F3SettingsDark.dc.html` | Налаштування нагадувань · темна | 390 × 844 | — | — | [PNG](screens/F3SettingsDark.png) |
| `F3ExactRevokedDark.dc.html` | Точні будильники відкликано · темна | 390 × 844 | ADR-028 | Банер з’являється на «Сьогодні», коли дозвіл відкликали, і зникає, щойно його надано. | [PNG](screens/F3ExactRevokedDark.png) |
| `F3WideReminders.dc.html` | Нагадування · широкий екран | 1280 × 800 | — | — | [PNG](screens/F3WideReminders.png) |

### Ф4 · Віджети: розміри, екземпляри, джерело, стани

Рішення: `design/README.md` §8ї. ADR: ADR-017. Тексти: [`strings/phases/f4.md`](strings/phases/f4.md). Артбордів: 7.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F4Sizes.dc.html` | Віджети · розміри й джерела | 390 × 844 | — | 4 × 4 «Майбутні» з днями; 2 × 2 проєкт «Дім» — «+» додає в цей проєкт; 2 × 2 компактний «Вхідні» з лічильником, без списку. | [PNG](screens/F4Sizes.png) |
| `F4Instances.dc.html` | Віджети · два незалежні екземпляри | 390 × 844 | ADR-017, ADR-025 | Два екземпляри: «Сьогодні» у світлій темі зі звичайним текстом і «Робота» в темній, фон прозорий на 60 %, текст великий. Зміна одного не змінює іншого. | [PNG](screens/F4Instances.png) |
| `F4SourcePicker.dc.html` | Віджет · вибір джерела | 390 × 844 | ADR-025 | — | [PNG](screens/F4SourcePicker.png) |
| `F4Complete.dc.html` | Віджет · виконання | 390 × 844 | — | Галочка виконує задачу без відкриття застосунку: рядок лишається закресленим з «Відмінити» без таймера (ADR-007), доки не виконано наступну задачу чи не відкрито застосунок. Запис іде через TaskRepository разом з outbox. | [PNG](screens/F4Complete.png) |
| `F4States.dc.html` | Віджет · стани | 390 × 844 | — | Порожній список, прихований вміст (налаштування приватності; після виходу з акаунта віджет теж ховає задачі) і помилка оновлення з часом останнього стану. | [PNG](screens/F4States.png) |
| `F4Config.dc.html` | Налаштування віджета · рядок і заголовок | 390 × 844 | — | — | [PNG](screens/F4Config.png) |
| `F4UpcomingDark.dc.html` | Віджет «Майбутні» · темна | 390 × 844 | — | Тема віджета «Як у системі»: у темній темі ті самі ролі, що й у застосунку. | [PNG](screens/F4UpcomingDark.png) |

### Ф5a і Ф5b · Вхід, хмара, синхронізація між пристроями

Рішення: `design/README.md` §8о. ADR: ADR-017, ADR-021, ADR-022. Тексти: [`strings/phases/f5.md`](strings/phases/f5.md). Артбордів: 9.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F5SignIn.dc.html` | Вхід в акаунт | 390 × 844 | — | — | [PNG](screens/F5SignIn.png) |
| `F5ClaimEmpty.dc.html` | Перший вхід · порожня хмара | 390 × 844 | — | — | [PNG](screens/F5ClaimEmpty.png) |
| `F5ClaimChoice.dc.html` | Перший вхід · у хмарі вже є дані | 390 × 844 | ADR-021 | — | [PNG](screens/F5ClaimChoice.png) |
| `F5AppendDryRun.dc.html` | Додати з копії · перевірка | 390 × 844 | — | — | [PNG](screens/F5AppendDryRun.png) |
| `F5SyncHealth.dc.html` | Стан синхронізації | 390 × 844 | — | — | [PNG](screens/F5SyncHealth.png) |
| `F5CloudDown.dc.html` | Хмара недоступна | 390 × 844 | — | — | [PNG](screens/F5CloudDown.png) |
| `F5OldVersion.dc.html` | Стара версія · синхронізацію призупинено | 390 × 844 | — | — | [PNG](screens/F5OldVersion.png) |
| `F5FirstRun.dc.html` | Ф5a · перший запуск на новому телефоні | 390 × 844 | ADR-021, ADR-023, ADR-025 | — | [PNG](screens/F5FirstRun.png) |
| `F5ReminderOtherPhone.dc.html` | Ф5b · нагадування на двох телефонах | 860 × 920 | ADR-022, ADR-033 | — | [PNG](screens/F5ReminderOtherPhone.png) |

### Ф5.1 · Регулярний імпорт із Todoist і завершення переходу

Рішення: `design/README.md` §8о. ADR: ADR-021. Тексти: [`strings/phases/f51.md`](strings/phases/f51.md). Артбордів: 6.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F51DryRun.dc.html` | Імпорт із Todoist · перевірка | 390 × 844 | ADR-022 | — | [PNG](screens/F51DryRun.png) |
| `F51NeedsReview.dc.html` | Імпорт · повтори для перевірки | 390 × 844 | ADR-024 | — | [PNG](screens/F51NeedsReview.png) |
| `F51Cutover.dc.html` | Перехід із Todoist · звірка й завершення | 390 × 844 | ADR-021 | — | [PNG](screens/F51Cutover.png) |
| `F51Browse.dc.html` | «Огляд» під час переходу (Ф5.1–Ф8) · уся прокрутка | 390 × 1316 | ADR-021 | — | [PNG](screens/F51Browse.png) |
| `F51CutoverConfirm.dc.html` | Перехід · завершити, не все перевірено | 390 × 844 | ADR-021 | — | [PNG](screens/F51CutoverConfirm.png) |
| `F51CutoverDone.dc.html` | Перехід завершено · кроки в Todoist | 390 × 844 | ADR-021 | — | [PNG](screens/F51CutoverDone.png) |

### Ф6a · Фільтри, Smart Views, шаблони

Рішення: `design/README.md` §8й. ADR: ADR-017. Тексти: [`strings/phases/f6a.md`](strings/phases/f6a.md). Артбордів: 10.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F6aFilters.dc.html` | Фільтри · список | 390 × 844 | — | — | [PNG](screens/F6aFilters.png) |
| `F6aBuilder.dc.html` | Конструктор фільтра | 390 × 844 | — | — | [PNG](screens/F6aBuilder.png) |
| `F6aFieldPicker.dc.html` | Вибір умови · семантика дат | 390 × 844 | — | — | [PNG](screens/F6aFieldPicker.png) |
| `F6aQuery.dc.html` | Запит текстом | 390 × 844 | — | Кома — нова група, як у Todoist. Текст і конструктор — той самий запит: перемикання нічого не губить. | [PNG](screens/F6aQuery.png) |
| `F6aQueryError.dc.html` | Запит з помилкою | 390 × 844 | — | — | [PNG](screens/F6aQueryError.png) |
| `F6aSmartView.dc.html` | Smart View · результат | 390 × 844 | — | — | [PNG](screens/F6aSmartView.png) |
| `F6aGroupSort.dc.html` | Групувати й сортувати | 390 × 844 | — | — | [PNG](screens/F6aGroupSort.png) |
| `F6aImportReview.dc.html` | Імпортований фільтр · перевірка | 390 × 844 | — | — | [PNG](screens/F6aImportReview.png) |
| `F6aTemplateApply.dc.html` | Застосувати шаблон | 390 × 844 | — | — | [PNG](screens/F6aTemplateApply.png) |
| `F6aSmartViewDark.dc.html` | Smart View · темна | 390 × 844 | ADR-018, ADR-024 | — | [PNG](screens/F6aSmartViewDark.png) |

### Ф6b · Дошка й календар

Рішення: `design/README.md` §8л. ADR: ADR-017. Тексти: [`strings/phases/f6b.md`](strings/phases/f6b.md). Артбордів: 15.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F6bBoard.dc.html` | Дошка проєкту | 390 × 844 | — | — | [PNG](screens/F6bBoard.png) |
| `F6bBoardMove.dc.html` | Дошка · перемістити картку | 390 × 844 | — | — | [PNG](screens/F6bBoardMove.png) |
| `F6bOverlap.dc.html` | Календар · перекриття й сума за день | 390 × 844 | — | Перекриття — блоки поруч, по половині ширини. Під датою — сума запланованих хвилин за день. Дотик і утримання на порожньому слоті створює задачу. | [PNG](screens/F6bOverlap.png) |
| `F6bSlotAdd.dc.html` | Календар · задача зі слота | 390 × 844 | ADR-024 | Дата, час і тривалість — зі слота (крок сітки 30 хв). «Скасувати» нічого не створює; після «Додати» — «Відмінити» (ADR-024). | [PNG](screens/F6bSlotAdd.png) |
| `F6bTrayDrop.dc.html` | Перетягнуто з «Без дати» | 390 × 844 | ADR-028, ADR-029 | Тривалість — 1 год за замовчуванням, якщо в задачі її не було. Дедлайн не змінюється. | [PNG](screens/F6bTrayDrop.png) |
| `F6bBlockActions.dc.html` | Блок календаря · дії без перетягування | 390 × 844 | — | Тривалість — 1 год за замовчуванням, якщо в задачі її не було. Дедлайн не змінюється. Ті самі дії, що й перетягування; доступні з TalkBack і клавіатури. Кожна — з «Відмінити». | [PNG](screens/F6bBlockActions.png) |
| `F6bWeek.dc.html` | Тиждень · появи, багатоденні й нічні блоки | 390 × 844 | — | — | [PNG](screens/F6bWeek.png) |
| `F6bViewOptions.dc.html` | Календар · налаштування вигляду | 390 × 844 | — | — | [PNG](screens/F6bViewOptions.png) |
| `F6bVirtualDrag.dc.html` | Перенести майбутню появу | 390 × 844 | — | — | [PNG](screens/F6bVirtualDrag.png) |
| `F6bDay.dc.html` | Календар · день | 390 × 844 | ADR-018 | — | [PNG](screens/F6bDay.png) |
| `F6bMonth.dc.html` | Календар · місяць | 390 × 844 | ADR-018, ADR-019 | — | [PNG](screens/F6bMonth.png) |
| `F6bTray.dc.html` | Панель «Без дати» над календарем | 390 × 844 | ADR-018 | — | [PNG](screens/F6bTray.png) |
| `F6bBoardDark.dc.html` | Дошка · темна | 390 × 844 | ADR-018 | — | [PNG](screens/F6bBoardDark.png) |
| `F6bCalendarDark.dc.html` | Календар · темна | 390 × 844 | ADR-018 | — | [PNG](screens/F6bCalendarDark.png) |
| `F6bWideWeek.dc.html` | Календар · тиждень, широкий | 1280 × 800 | ADR-018 | — | [PNG](screens/F6bWideWeek.png) |

### Ф6c · Налаштування, історія, коментарі, копії

Рішення: `design/README.md` §8к. ADR: ADR-017. Тексти: [`strings/phases/f6c.md`](strings/phases/f6c.md). Артбордів: 9.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F6cSettings.dc.html` | Налаштування · повний екран | 390 × 844 | — | — | [PNG](screens/F6cSettings.png) |
| `F6cLanguage.dc.html` | Вибір мови | 390 × 844 | — | — | [PNG](screens/F6cLanguage.png) |
| `F6cPrivacy.dc.html` | Приватність | 390 × 844 | — | — | [PNG](screens/F6cPrivacy.png) |
| `F6cBackupEncrypt.dc.html` | Шифрування резервних копій | 390 × 844 | — | — | [PNG](screens/F6cBackupEncrypt.png) |
| `F6cRestorePassword.dc.html` | Відновлення · неправильний пароль | 390 × 844 | — | — | [PNG](screens/F6cRestorePassword.png) |
| `F6cHistory.dc.html` | Історія задачі | 390 × 844 | — | — | [PNG](screens/F6cHistory.png) |
| `F6cComments.dc.html` | Коментарі з Markdown | 390 × 844 | — | — | [PNG](screens/F6cComments.png) |
| `F6cDescriptionEdit.dc.html` | Опис · Markdown і текст із Todoist | 390 × 844 | — | — | [PNG](screens/F6cDescriptionEdit.png) |
| `F6cTrashPreview.dc.html` | Кошик · перегляд проєкту | 390 × 844 | — | — | [PNG](screens/F6cTrashPreview.png) |

### Ф7 · Web

Рішення: `design/README.md` §8м. ADR: ADR-017, ADR-018. Тексти: [`strings/phases/f7.md`](strings/phases/f7.md). Артбордів: 7.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F7WebDesktop.dc.html` | Web · браузер на компʼютері | 1440 × 900 | ADR-018, ADR-033 | — | [PNG](screens/F7WebDesktop.png) |
| `F7WebShortcuts.dc.html` | Web · клавіші | 1440 × 900 | ADR-018 | — | [PNG](screens/F7WebShortcuts.png) |
| `F7WebContextMenu.dc.html` | Web · меню правої кнопки | 1440 × 900 | ADR-018 | — | [PNG](screens/F7WebContextMenu.png) |
| `F7WebOffline.dc.html` | Web · без мережі | 1440 × 900 | ADR-018 | — | [PNG](screens/F7WebOffline.png) |
| `F7WebSignIn.dc.html` | Web · перший вхід | 1440 × 900 | — | — | [PNG](screens/F7WebSignIn.png) |
| `F7WebCleared.dc.html` | Web · браузер очистив сховище | 1440 × 900 | — | — | [PNG](screens/F7WebCleared.png) |
| `F7WebPhone.dc.html` | Web · телефон, 360 px | 360 × 780 | ADR-019 | — | [PNG](screens/F7WebPhone.png) |

### Ф8 · Desktop (Windows) і кінцевий «Огляд» із бічною панеллю

Рішення: `design/README.md` §8н. ADR: ADR-017, ADR-018, ADR-021. Тексти: [`strings/phases/f8.md`](strings/phases/f8.md). Артбордів: 8.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `BrowseFinal.dc.html` | «Огляд» після Ф8 · уся прокрутка | 390 × 1316 | ADR-018 | — | [PNG](screens/BrowseFinal.png) |
| `BrowseFinalDark.dc.html` | «Огляд» після Ф8 · темна | 390 × 1316 | ADR-018 | — | [PNG](screens/BrowseFinalDark.png) |
| `F8Window.dc.html` | Desktop · вікно застосунку | 1440 × 900 | ADR-033 | — | [PNG](screens/F8Window.png) |
| `F8GlobalQuickAdd.dc.html` | Desktop · глобальне швидке додавання | 1440 × 900 | — | — | [PNG](screens/F8GlobalQuickAdd.png) |
| `F8Tray.dc.html` | Desktop · меню в треї | 1440 × 900 | ADR-033 | — | [PNG](screens/F8Tray.png) |
| `F8Notification.dc.html` | Desktop · системне сповіщення | 1440 × 900 | — | — | [PNG](screens/F8Notification.png) |
| `F8Settings.dc.html` | Desktop · налаштування ПК і нагадувань | 1440 × 900 | ADR-021, ADR-028 | — | [PNG](screens/F8Settings.png) |
| `F8FirstRun.dc.html` | Desktop · перший запуск і вхід | 1440 × 900 | ADR-021 | — | [PNG](screens/F8FirstRun.png) |

### Ф8.1 · Вкладка «Підписки»

Рішення: `design/README.md` §8щ. ADR: ADR-026, ADR-027. План: `docs/plans/F8_1_PLAN.md`. Тексти: [`strings/phases/f81.md`](strings/phases/f81.md). Артбордів: 12.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F81Subs.dc.html` | Підписки · список | 390 × 844 | ADR-027 | Підсумок за ADR-026 п. 7 і ADR-027: «до сплати» — платежі з датою в поточному місяці (207,00 zł + 60,00 $ + 250,00 ₴ + 4,51 € ≈ 498,74 zł), середнє — місячний еквівалент усіх активних, крім разових, за тим самим курсом. Приклади: Netflix, Київстар, Todoist Pro, Hetzner — авто-продовження; інтернет і OC — вручну. | [PNG](screens/F81Subs.png) |
| `F81SubsCalendar.dc.html` | Підписки · календар місяця | 390 × 844 | ADR-027 | — | [PNG](screens/F81SubsCalendar.png) |
| `F81SubsSummary.dc.html` | Підписки · підсумки й категорії | 390 × 844 | ADR-027 | — | [PNG](screens/F81SubsSummary.png) |
| `F81SubDetail.dc.html` | Підписка · деталі, уся прокрутка | 390 × 1180 | — | — | [PNG](screens/F81SubDetail.png) |
| `F81SubForm.dc.html` | Нова підписка · форма, уся прокрутка | 390 × 940 | — | — | [PNG](screens/F81SubForm.png) |
| `F81SubsPaid.dc.html` | Підписки · оплачено, «Відмінити» | 390 × 844 | ADR-027, ADR-028 | «Відмінити» скасовує платіж і повертає `next_due_date`; авто-продовження з двох пристроїв не дублює платіж (ADR-026 п. 5). | [PNG](screens/F81SubsPaid.png) |
| `F81SubsEmpty.dc.html` | Підписки · порожньо | 390 × 844 | — | — | [PNG](screens/F81SubsEmpty.png) |
| `F81SubsDark.dc.html` | Підписки · темна | 390 × 844 | ADR-027 | — | [PNG](screens/F81SubsDark.png) |
| `F81Pl200.dc.html` | Польська · шрифт 200 % · пʼять вкладок, короткі підписи 16 sp, 360 dp | 360 × 800 | ADR-027, ADR-032 | Короткі підписи ADR-027 по 16 sp, вибраний теж 500 (роль 16/22/500); вибір показує заливка й колір. Найдовший — «Płatności», 67,5 dp зі слота 70,4 dp («Skrzynka» — 65,5 dp). | [PNG](screens/F81Pl200.png) |
| `F81SubsWide.dc.html` | Підписки · широкий екран (expanded) | 1280 × 800 | ADR-027 | — | [PNG](screens/F81SubsWide.png) |
| `F81SubsSettings.dc.html` | Налаштування · Підписки: вкладка, валюта, нагадування | 390 × 720 | ADR-027 | Перемикач вкладки діє лише на цьому пристрої; основна валюта синхронізується (`ViewSettings`). Курс — таблиця A НБП, не частіше ніж раз на 12 год. | [PNG](screens/F81SubsSettings.png) |
| `F81SubsNoRate.dc.html` | Підписки · курсу ще немає (верх екрана) | 390 × 400 | ADR-027 | — | [PNG](screens/F81SubsNoRate.png) |

### Ф9 · Опційне після стабілізації

Рішення: `design/README.md` §8п. ADR: ADR-017. Тексти: [`strings/phases/f9.md`](strings/phases/f9.md). Артбордів: 11.

| Артборд | Що на ньому | Розмір | ADR | Нотатка | Еталон |
| --- | --- | --- | --- | --- | --- |
| `F9Merge.dc.html` | Ф9 · повне обʼєднання двох наборів | 390 × 844 | ADR-018, ADR-024 | — | [PNG](screens/F9Merge.png) |
| `F9Conflicts.dc.html` | Ф9 · конфлікти поруч | 390 × 844 | ADR-028 | — | [PNG](screens/F9Conflicts.png) |
| `F9ReminderInterval.dc.html` | Ф9 · розширений повтор нагадування | 390 × 844 | ADR-024 | — | [PNG](screens/F9ReminderInterval.png) |
| `F9UrgentReminder.dc.html` | Ф9 · термінове нагадування на весь екран | 390 × 844 | — | — | [PNG](screens/F9UrgentReminder.png) |
| `F9MorningSummary.dc.html` | Ф9 · ранкове зведення | 390 × 844 | ADR-033 | — | [PNG](screens/F9MorningSummary.png) |
| `F9Voice.dc.html` | Ф9 · голосове додавання | 390 × 844 | — | — | [PNG](screens/F9Voice.png) |
| `F9Attachments.dc.html` | Ф9 · файли в задачі | 390 × 844 | — | — | [PNG](screens/F9Attachments.png) |
| `F9Location.dc.html` | Ф9 · нагадування за місцем | 390 × 844 | — | — | [PNG](screens/F9Location.png) |
| `F9CalendarSync.dc.html` | Ф9 · календар телефона | 390 × 844 | — | — | [PNG](screens/F9CalendarSync.png) |
| `F9Lock.dc.html` | Ф9 · блокування PIN або відбитком | 390 × 844 | — | — | [PNG](screens/F9Lock.png) |
| `F9FilterAutocomplete.dc.html` | Ф9 · автодоповнення мови фільтрів | 390 × 844 | ADR-024 | — | [PNG](screens/F9FilterAutocomplete.png) |
