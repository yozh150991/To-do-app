# Артборди: що до якого PR

Згенеровано з `design/canvas/project/canvas.json`. Назва — як на канвасі; PNG — еталон у `screens/` (лише Ф1a, 1×, 256 кольорів: кольори брати з `Theme.kt`, не з PNG).

## Ф1a — до плану `docs/plans/F1A_PLAN.md`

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

## Пізніші фази — довідково

Ці макети не входять у Ф1a. Перед кожною фазою їх треба звірити з тодішньою специфікацією й зробити для фази свій handoff.


### Кінцевий стан · «Огляд» і бічна панель після Ф8

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `BrowseFinal.dc.html` | «Огляд» після Ф8 · уся прокрутка | 390 × 1316 |
| `BrowseFinalDark.dc.html` | «Огляд» після Ф8 · темна | 390 × 1316 |

### Ф1b · проєкти, секції, мітки, масові дії, пошук, кошик

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F1bProject.dc.html` | Проєкт із секціями | 390 × 844 |
| `F1bSectionMenu.dc.html` | Меню секції | 390 × 844 |
| `F1bSectionDelete.dc.html` | Видалення секції | 390 × 844 |
| `F1bViewOptions.dc.html` | Вигляд проєкту | 390 × 844 |
| `F1bBrowse.dc.html` | Огляд · Ф1b | 390 × 844 |
| `F1bLabels.dc.html` | Мітки | 390 × 844 |
| `F1bLabelMerge.dc.html` | Об’єднання міток | 390 × 844 |
| `F1bLabelPicker.dc.html` | Вибір міток | 390 × 844 |
| `F1bLabel.dc.html` | Мітка | 390 × 844 |
| `F1bDetail.dc.html` | Деталі · Ф1b | 390 × 844 |
| `F1bDuration.dc.html` | Тривалість | 390 × 844 |
| `F1bLinkConfirm.dc.html` | Відкрити посилання | 390 × 844 |
| `F1bBulk.dc.html` | Масовий вибір | 390 × 844 |
| `F1bBulkMore.dc.html` | Масовий вибір · ще | 390 × 844 |
| `F1bBulkConfirm.dc.html` | Масова дія · підтвердження | 390 × 844 |
| `F1bBulkUndo.dc.html` | Масова дія · Відмінити | 390 × 844 |
| `F1bSearch.dc.html` | Пошук | 390 × 844 |
| `F1bSearchEmpty.dc.html` | Пошук · нічого | 390 × 844 |
| `F1bTrash.dc.html` | Кошик | 390 × 844 |
| `F1bTrashEmpty.dc.html` | Очистити кошик | 390 × 844 |
| `F1bSearchStart.dc.html` | Пошук · до введення | 390 × 844 |

### Ф1b · темна тема й широкий екран

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F1bProjectDark.dc.html` | Проєкт із секціями · темна | 390 × 844 |
| `F1bDetailDark.dc.html` | Деталі · Ф1b · темна | 390 × 844 |
| `F1bBulkDark.dc.html` | Масовий вибір · темна | 390 × 844 |
| `F1bSearchDark.dc.html` | Пошук · темна | 390 × 844 |
| `F1bLabelsDark.dc.html` | Мітки · темна | 390 × 844 |
| `F1bTrashDark.dc.html` | Кошик · темна | 390 × 844 |
| `F1bWideProject.dc.html` | Проєкт · широкий екран | 1280 × 800 |
| `F1bWideSearch.dc.html` | Пошук · широкий екран | 1280 × 800 |

### Ф2 · повний Quick Add, «Поділитися», повтори

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F2QuickAddFull.dc.html` | Quick Add · повний синтаксис | 390 × 844 |
| `F2QuickAddAmbiguous.dc.html` | Quick Add · неоднозначне | 390 × 844 |
| `F2QuickAddText.dc.html` | Quick Add · текст і опис | 390 × 844 |
| `F2QuickAddRepeat.dc.html` | Quick Add · повтор | 390 × 844 |
| `F2Multiline.dc.html` | Багаторядкове вставлення | 390 × 844 |
| `F2QuickAddSettings.dc.html` | Налаштування Quick Add | 390 × 844 |
| `F2ShareSingle.dc.html` | Поділитися · одне посилання | 390 × 844 |
| `F2ShareMultiple.dc.html` | Поділитися · кілька | 390 × 844 |
| `F2RepeatPicker.dc.html` | Вибір повтору | 390 × 844 |
| `F2RecurToday.dc.html` | Повтори на «Сьогодні» | 390 × 844 |
| `F2RecurActions.dc.html` | Дії з повтором | 390 × 844 |
| `F2RecurStop.dc.html` | Зупинити повтор | 390 × 844 |

### Ф2 · темна тема й широкий екран

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F2QuickAddFullDark.dc.html` | Quick Add · усі токени · темна | 390 × 844 |
| `F2QuickAddAmbiguousDark.dc.html` | Quick Add · неоднозначне · темна | 390 × 844 |
| `F2RepeatPickerDark.dc.html` | Вибір повтору · темна | 390 × 844 |
| `F2RecurTodayDark.dc.html` | Сьогодні з повторами · темна | 390 × 844 |
| `F2ShareMultipleDark.dc.html` | Поділитися кількома · темна | 390 × 844 |
| `F2WideQuickAdd.dc.html` | Quick Add · широкий екран | 1280 × 800 |
| `F2WideRepeat.dc.html` | Вибір повтору · широкий екран | 1280 × 800 |

### Ф3 · нагадування: кілька, повтор, сповіщення, доставка

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F3Reminders.dc.html` | Кілька нагадувань | 390 × 844 |
| `F3ReminderAdd.dc.html` | Нове нагадування | 390 × 844 |
| `F3ReminderDaily.dc.html` | Щоденне нагадування до виконання | 390 × 844 |
| `F3ReminderRecurring.dc.html` | Нагадування в повторюваній задачі | 390 × 844 |
| `F3QuickAddReminder.dc.html` | Quick Add · нагадування з повтором | 390 × 844 |
| `F3Notifications.dc.html` | Сповіщення · дії | 390 × 844 |
| `F3Snoozed.dc.html` | Відкладене нагадування | 390 × 844 |
| `F3Settings.dc.html` | Налаштування нагадувань | 390 × 844 |
| `F3ExactRevoked.dc.html` | Точні будильники відкликано | 390 × 844 |
| `F3StopRecur.dc.html` | Зупинити повтор · нагадування | 390 × 844 |

### Ф3 · темна тема й широкий екран

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F3RemindersDark.dc.html` | Кілька нагадувань · темна | 390 × 844 |
| `F3ReminderRecurringDark.dc.html` | Нагадування в повторюваній задачі · темна | 390 × 844 |
| `F3NotificationsDark.dc.html` | Сповіщення · дії · темна | 390 × 844 |
| `F3SettingsDark.dc.html` | Налаштування нагадувань · темна | 390 × 844 |
| `F3ExactRevokedDark.dc.html` | Точні будильники відкликано · темна | 390 × 844 |
| `F3WideReminders.dc.html` | Нагадування · широкий екран | 1280 × 800 |

### Ф4 · віджети: розміри, екземпляри, джерело, стани

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F4Sizes.dc.html` | Віджети · розміри й джерела | 390 × 844 |
| `F4Instances.dc.html` | Віджети · два незалежні екземпляри | 390 × 844 |
| `F4SourcePicker.dc.html` | Віджет · вибір джерела | 390 × 844 |
| `F4Complete.dc.html` | Віджет · виконання | 390 × 844 |
| `F4States.dc.html` | Віджет · стани | 390 × 844 |
| `F4Config.dc.html` | Налаштування віджета · рядок і заголовок | 390 × 844 |
| `F4UpcomingDark.dc.html` | Віджет «Майбутні» · темна | 390 × 844 |

### Ф6a · фільтри, Smart Views, шаблони

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F6aFilters.dc.html` | Фільтри · список | 390 × 844 |
| `F6aBuilder.dc.html` | Конструктор фільтра | 390 × 844 |
| `F6aFieldPicker.dc.html` | Вибір умови · семантика дат | 390 × 844 |
| `F6aQuery.dc.html` | Запит текстом | 390 × 844 |
| `F6aQueryError.dc.html` | Запит з помилкою | 390 × 844 |
| `F6aSmartView.dc.html` | Smart View · результат | 390 × 844 |
| `F6aGroupSort.dc.html` | Групувати й сортувати | 390 × 844 |
| `F6aImportReview.dc.html` | Імпортований фільтр · перевірка | 390 × 844 |
| `F6aTemplateApply.dc.html` | Застосувати шаблон | 390 × 844 |
| `F6aSmartViewDark.dc.html` | Smart View · темна | 390 × 844 |

### Ф1b за ADR-016 і Ф6c · виконані, копії, налаштування, історія, коментарі

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F1bDone.dc.html` | Виконані (Ф1b, ADR-016) | 390 × 844 |
| `F1bAutoBackup.dc.html` | Автоматична копія (Ф1b, ADR-016) | 390 × 844 |
| `F6cSettings.dc.html` | Налаштування · повний екран | 390 × 844 |
| `F6cLanguage.dc.html` | Вибір мови | 390 × 844 |
| `F6cPrivacy.dc.html` | Приватність | 390 × 844 |
| `F6cBackupEncrypt.dc.html` | Шифрування резервних копій | 390 × 844 |
| `F6cRestorePassword.dc.html` | Відновлення · неправильний пароль | 390 × 844 |
| `F6cHistory.dc.html` | Історія задачі | 390 × 844 |
| `F6cComments.dc.html` | Коментарі з Markdown | 390 × 844 |
| `F6cDescriptionEdit.dc.html` | Опис · Markdown і текст із Todoist | 390 × 844 |
| `F6cTrashPreview.dc.html` | Кошик · перегляд проєкту | 390 × 844 |

### Ф6b · дошка й календар

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F6bBoard.dc.html` | Дошка проєкту | 390 × 844 |
| `F6bBoardMove.dc.html` | Дошка · перемістити картку | 390 × 844 |
| `F6bOverlap.dc.html` | Календар · перекриття й сума за день | 390 × 844 |
| `F6bSlotAdd.dc.html` | Календар · задача зі слота | 390 × 844 |
| `F6bTrayDrop.dc.html` | Перетягнуто з «Без дати» | 390 × 844 |
| `F6bBlockActions.dc.html` | Блок календаря · дії без перетягування | 390 × 844 |
| `F6bWeek.dc.html` | Тиждень · появи, багатоденні й нічні блоки | 390 × 844 |
| `F6bViewOptions.dc.html` | Календар · налаштування вигляду | 390 × 844 |
| `F6bVirtualDrag.dc.html` | Перенести майбутню появу | 390 × 844 |
| `F6bDay.dc.html` | Календар · день | 390 × 844 |
| `F6bMonth.dc.html` | Календар · місяць | 390 × 844 |
| `F6bTray.dc.html` | Панель «Без дати» над календарем | 390 × 844 |
| `F6bBoardDark.dc.html` | Дошка · темна | 390 × 844 |
| `F6bCalendarDark.dc.html` | Календар · темна | 390 × 844 |
| `F6bWideWeek.dc.html` | Календар · тиждень, широкий | 1280 × 800 |

### Ф7 · Web

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F7WebDesktop.dc.html` | Web · браузер на компʼютері | 1440 × 900 |
| `F7WebShortcuts.dc.html` | Web · клавіші | 1440 × 900 |
| `F7WebContextMenu.dc.html` | Web · меню правої кнопки | 1440 × 900 |
| `F7WebOffline.dc.html` | Web · без мережі | 1440 × 900 |
| `F7WebSignIn.dc.html` | Web · перший вхід | 1440 × 900 |
| `F7WebCleared.dc.html` | Web · браузер очистив сховище | 1440 × 900 |
| `F7WebPhone.dc.html` | Web · телефон, 360 px | 360 × 780 |

### Ф8 · Desktop (Windows)

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F8Window.dc.html` | Desktop · вікно застосунку | 1440 × 900 |
| `F8GlobalQuickAdd.dc.html` | Desktop · глобальне швидке додавання | 1440 × 900 |
| `F8Tray.dc.html` | Desktop · меню в треї | 1440 × 900 |
| `F8Notification.dc.html` | Desktop · системне сповіщення | 1440 × 900 |
| `F8Settings.dc.html` | Desktop · налаштування ПК і нагадувань | 1440 × 900 |

### Ф5a, Ф5b, Ф5.1 · вхід, синхронізація, імпорт із Todoist

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F5SignIn.dc.html` | Вхід в акаунт | 390 × 844 |
| `F5ClaimEmpty.dc.html` | Перший вхід · порожня хмара | 390 × 844 |
| `F5ClaimChoice.dc.html` | Перший вхід · у хмарі вже є дані | 390 × 844 |
| `F5AppendDryRun.dc.html` | Додати з копії · перевірка | 390 × 844 |
| `F5SyncHealth.dc.html` | Стан синхронізації | 390 × 844 |
| `F5CloudDown.dc.html` | Хмара недоступна | 390 × 844 |
| `F5OldVersion.dc.html` | Стара версія · синхронізацію призупинено | 390 × 844 |
| `F51DryRun.dc.html` | Імпорт із Todoist · перевірка | 390 × 844 |
| `F51NeedsReview.dc.html` | Імпорт · повтори для перевірки | 390 × 844 |
| `F51Cutover.dc.html` | Перехід із Todoist · звірка й завершення | 390 × 844 |

### Ф9 · опційне після стабілізації

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F9Merge.dc.html` | Ф9 · повне обʼєднання двох наборів | 390 × 844 |
| `F9Conflicts.dc.html` | Ф9 · конфлікти поруч | 390 × 844 |
| `F9ReminderInterval.dc.html` | Ф9 · розширений повтор нагадування | 390 × 844 |
| `F9UrgentReminder.dc.html` | Ф9 · термінове нагадування на весь екран | 390 × 844 |
| `F9MorningSummary.dc.html` | Ф9 · ранкове зведення | 390 × 844 |
| `F9Voice.dc.html` | Ф9 · голосове додавання | 390 × 844 |
| `F9Attachments.dc.html` | Ф9 · файли в задачі | 390 × 844 |
| `F9Location.dc.html` | Ф9 · нагадування за місцем | 390 × 844 |
| `F9CalendarSync.dc.html` | Ф9 · календар телефона | 390 × 844 |
| `F9Lock.dc.html` | Ф9 · блокування PIN або відбитком | 390 × 844 |
| `F9FilterAutocomplete.dc.html` | Ф9 · автодоповнення мови фільтрів | 390 × 844 |

### Вихід із Todoist · прогалини П9, П11–П13, П15 (ADR-021)

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F2Deferred.dc.html` | Ф2 · «Лишилися в Todoist» з доімпортом повторів | 390 × 844 |
| `F2ImportScript.dc.html` | Ф2 · скрипт у режимі повторів · звіт | 1280 × 800 |
| `F2ImportPreview.dc.html` | Ф2 · перевірка файлу повторів | 390 × 844 |
| `F2ImportDone.dc.html` | Ф2 · повтори додано | 390 × 844 |
| `F2NeedsReview.dc.html` | Ф2 · потрібно перевірити повтор | 390 × 844 |
| `F5FirstRun.dc.html` | Ф5a · перший запуск на новому телефоні | 390 × 844 |
| `F51Browse.dc.html` | «Огляд» під час переходу (Ф5.1–Ф8) · уся прокрутка | 390 × 1316 |
| `F51CutoverConfirm.dc.html` | Перехід · завершити, не все перевірено | 390 × 844 |
| `F51CutoverDone.dc.html` | Перехід завершено · кроки в Todoist | 390 × 844 |
| `F8FirstRun.dc.html` | Desktop · перший запуск і вхід | 1440 × 900 |

### Звірка з UX discovery · UV9, UV10, UV13 (ADR-022)

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F5ReminderOtherPhone.dc.html` | Ф5b · нагадування на двох телефонах | 860 × 920 |

### Ф8.1 · Підписки (ADR-026, ADR-027)

| Артборд | Що на ньому | Розмір |
| --- | --- | --- |
| `F81Subs.dc.html` | Підписки · список | 390 × 844 |
| `F81SubsCalendar.dc.html` | Підписки · календар місяця | 390 × 844 |
| `F81SubsSummary.dc.html` | Підписки · підсумки й категорії | 390 × 844 |
| `F81SubDetail.dc.html` | Підписка · деталі, уся прокрутка | 390 × 1180 |
| `F81SubForm.dc.html` | Нова підписка · форма, уся прокрутка | 390 × 940 |
| `F81SubsPaid.dc.html` | Підписки · оплачено, «Відмінити» | 390 × 844 |
| `F81SubsEmpty.dc.html` | Підписки · порожньо | 390 × 844 |
| `F81SubsDark.dc.html` | Підписки · темна | 390 × 844 |
| `F81Pl200.dc.html` | Польська · шрифт 200 % · пʼять вкладок, короткі підписи 16 sp, 360 dp | 360 × 800 |
| `F81SubsWide.dc.html` | Підписки · широкий екран (expanded) | 1280 × 800 |
| `F81SubsSettings.dc.html` | Налаштування · Підписки: вкладка, валюта, нагадування | 390 × 720 |
| `F81SubsNoRate.dc.html` | Підписки · курсу ще немає (верх екрана) | 390 × 400 |
