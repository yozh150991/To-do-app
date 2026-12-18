package io.github.yozh150991.todo.ui

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.PathEasing
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/*
 * Visual system of the app (spec §1.3, UX_SPEC §9): own palette, type scale, shapes and sizes.
 * Source of the values: the design canvas "To-do app — дизайн Ф1a", artboard "Токени".
 *
 * Replaces LightColors, DarkColors and AppTheme in App.kt (delete them there).
 *
 * Which role goes where:
 *  - screen and sheet background ......... colorScheme.surface
 *  - task tile, list tile, bottom bar ..... AppTheme.colors.tile
 *  - main text / meta line and icons ...... onSurface / onSurfaceVariant
 *  - actions; a date or time that is today  primary
 *  - selected tab, Quick Add tokens/chips . primaryContainer / onPrimaryContainer
 *  - "+" button (FAB) and nothing else .... tertiaryContainer / onTertiaryContainer
 *  - overdue date, errors ................. error (always with an icon or a word, UX_SPEC §6)
 *  - snackbar with Undo ................... inverseSurface / inverseOnSurface, action inversePrimary
 *  - snackbar "Зміну не збережено" ........ the same, plus an error icon in the dark scheme's error
 *                                            colour; no coloured stripe (ADR-013)
 *  - selected row on wide screens ......... secondaryContainer
 *  - swipe right (complete) ............... primary / onPrimary
 *  - swipe left (schedule) ................ primaryContainer / onPrimaryContainer
 *  - priority .............................. AppTheme.colors.priority*, on the checkbox only
 *  - Quick Add token that needs a choice .. priority2Container / onPriority2Container ("03.04", "!30хв")
 *  - calendar block coloured by project ... ProjectColor.lightContainer / darkContainer, text onSurface
 *  - calendar event of a p2 / p1 task ..... priority2Container / onPriority2Container,
 *                                            errorContainer / onErrorContainer
 *  - warning banner (reminders may be late)  AppTheme.colors.warning*
 *  - project and label colour .............. ProjectColor (the dot, and label text)
 *  - disabled text and icons ............... onSurface at 38 % (Material 3 disabled content)
 *  - scrim under a modal sheet ............. scrim at 32 % (BottomSheetDefaults.ScrimColor)
 *
 * Every colour on the design canvas maps to one of these roles (ADR-011). The only exceptions are
 * Android's own windows drawn for context: permission dialog, notification, lock screen,
 * keyboard and the home-screen wallpaper behind a widget.
 *
 * One rule for dates in a task row: neutral onSurfaceVariant by default; today -> primary, Medium;
 * overdue -> error, Medium, with the alert icon. The icon is a calendar when a date is written and
 * a clock when only the time is (Today, Upcoming). A deadline has the hourglass icon; the flag icon
 * means priority. A deadline in a row reads "сьогодні", "ще 3 дні" within 7 days and the date
 * ("30 груд.") further out, never a bare number of days: that would read as a duration (ADR-009).
 */

// ---------------------------------------------------------------------------------------------
// Colours
// ---------------------------------------------------------------------------------------------

private val LightColors: ColorScheme = lightColorScheme(
    primary = Color(0xFF0B5B45),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFCBEBDC),
    onPrimaryContainer = Color(0xFF062A1F),
    inversePrimary = Color(0xFF7FDDB8),
    secondary = Color(0xFF3F5A4E),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDCE7DF),
    onSecondaryContainer = Color(0xFF14201A),
    tertiary = Color(0xFF4A6400),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFC5F04A),
    onTertiaryContainer = Color(0xFF172100),
    background = Color(0xFFF1F4EE),
    onBackground = Color(0xFF121A16),
    surface = Color(0xFFF1F4EE),
    onSurface = Color(0xFF121A16),
    surfaceVariant = Color(0xFFE6EBE3),
    onSurfaceVariant = Color(0xFF4D5B54),
    surfaceTint = Color(0xFF0B5B45),
    inverseSurface = Color(0xFF27312C),
    inverseOnSurface = Color(0xFFECF1EC),
    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFBDAD5),
    onErrorContainer = Color(0xFF5C100B),
    outline = Color(0xFF77847C),
    outlineVariant = Color(0xFFD3D9D2),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFF8FAF5),
    surfaceDim = Color(0xFFD8DDD5),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF6F8F3),
    surfaceContainer = Color(0xFFEBEFE8),
    surfaceContainerHigh = Color(0xFFE6EBE3),
    surfaceContainerHighest = Color(0xFFE0E5DD),
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = Color(0xFF7FDDB8),
    onPrimary = Color(0xFF00382A),
    primaryContainer = Color(0xFF0E4F3C),
    onPrimaryContainer = Color(0xFFC3F2DE),
    inversePrimary = Color(0xFF0B5B45),
    secondary = Color(0xFFB4CCBF),
    onSecondary = Color(0xFF20352B),
    secondaryContainer = Color(0xFF26342D),
    onSecondaryContainer = Color(0xFFD0E8DA),
    // Less saturated lime in the dark theme: #C5F04A vibrates on the dark background (ADR-007).
    tertiary = Color(0xFFC1DC74),
    onTertiary = Color(0xFF263500),
    tertiaryContainer = Color(0xFFC1DC74),
    onTertiaryContainer = Color(0xFF172100),
    background = Color(0xFF0C1310),
    onBackground = Color(0xFFE4EBE6),
    surface = Color(0xFF0C1310),
    onSurface = Color(0xFFE4EBE6),
    surfaceVariant = Color(0xFF2C3832),
    onSurfaceVariant = Color(0xFFA5B3AB),
    surfaceTint = Color(0xFF7FDDB8),
    inverseSurface = Color(0xFFE4EBE6),
    inverseOnSurface = Color(0xFF27312C),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF5C1A14),
    onErrorContainer = Color(0xFFFFDAD5),
    outline = Color(0xFF83918A),
    outlineVariant = Color(0xFF34423B),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF323E38),
    surfaceDim = Color(0xFF0C1310),
    surfaceContainerLowest = Color(0xFF080D0B),
    surfaceContainerLow = Color(0xFF111815),
    surfaceContainer = Color(0xFF1C2822),
    surfaceContainerHigh = Color(0xFF242F2A),
    surfaceContainerHighest = Color(0xFF2C3832),
)

/**
 * Colours Material 3 has no role for.
 *
 * Priority lives on the checkbox only and never rests on hue alone (UX_SPEC §6): the four levels
 * also differ by border weight and fill.
 *  - p1: border [Dimens.CheckboxBorderPriority1], filled with [priority1Container]
 *  - p2: border [Dimens.CheckboxBorder], filled with [priority2Container]
 *  - p3: border [Dimens.CheckboxBorder], no fill
 *  - p4: border [Dimens.CheckboxBorderPriority4], no fill
 * p1 deliberately shares the red of `error`: "most important" and "overdue" are both "look here",
 * and they differ by form (a checkbox against a date with an icon), not by a second shade of red.
 */
@Immutable
data class AppColors(
    /** Background of a task tile, a list tile and the bottom bar; one step above the screen. */
    val tile: Color,
    val priority1: Color,
    val priority1Container: Color,
    /** Text on [priority1Container]: the `p1` token and chip in Quick Add. */
    val onPriority1Container: Color,
    val priority2: Color,
    val priority2Container: Color,
    /** Text on [priority2Container]: a calendar event of a p2 task; a Quick Add token that needs a choice. */
    val onPriority2Container: Color,
    val priority3: Color,
    val priority4: Color,
    /** Icon and text of a warning banner ("reminders may be late"); always with an icon (UX_SPEC §6). */
    val warning: Color,
    val warningContainer: Color,
    /** 1.5 dp inner border of the warning banner. */
    val warningOutline: Color,
)

private val LightAppColors = AppColors(
    tile = Color(0xFFFFFFFF),
    priority1 = Color(0xFFB3261E),
    priority1Container = Color(0xFFFBDAD5),
    onPriority1Container = Color(0xFF8C1D18),
    priority2 = Color(0xFFBF7300),
    priority2Container = Color(0xFFFBEACB),
    onPriority2Container = Color(0xFF4A2C00),
    priority3 = Color(0xFF2866C4),
    priority4 = Color(0xFF77847C),
    warning = Color(0xFF8A4B00),
    warningContainer = Color(0xFFFFF6E5),
    warningOutline = Color(0xFFF0D9AE),
)

private val DarkAppColors = AppColors(
    tile = Color(0xFF1C2822),
    priority1 = Color(0xFFFFB4AB),
    priority1Container = Color(0xFF5C1A14),
    onPriority1Container = Color(0xFFFFDAD5),
    priority2 = Color(0xFFF0B14E),
    priority2Container = Color(0xFF40300C),
    onPriority2Container = Color(0xFFFBEACB),
    priority3 = Color(0xFF86B6FF),
    priority4 = Color(0xFF83918A),
    warning = Color(0xFFF0B14E),
    warningContainer = Color(0xFF2E2308),
    warningOutline = Color(0xFF5C4516),
)

/**
 * Colours a person picks for a project or a label (ADR-011). Each has a light and a dark tone.
 * As a dot or an icon every tone has at least 3:1 on surface and surfaceContainerLowest. As label text
 * in the light theme only Purple, Blue and Brick reach 4.5:1, and only on surface and tile; on a tinted
 * chip or a selected row (surfaceVariant, secondaryContainer) the name is onSurface and only the tag
 * icon takes the colour (ADR-017). With the other tones the icon takes the colour and the name stays
 * onSurfaceVariant. All dark tones reach 4.5:1.
 *
 * [lightContainer] / [darkContainer] fill a calendar block of a task in this project (Ф6b, ADR-017):
 * the tone at 14 % over tile in the light theme and 22 % over tile in the dark one. Text on them is
 * onSurface (at least 7:1); the 3 dp stripe on the start edge is the tone itself.
 * The colour is never the only sign of a project: its name is always next to it (UX_SPEC §6).
 */
enum class ProjectColor(
    val light: Color,
    val dark: Color,
    val lightContainer: Color,
    val darkContainer: Color,
) {
    Purple(Color(0xFF7A4FD0), Color(0xFFC9B2FF), Color(0xFFECE6F8), Color(0xFF424653)),
    Teal(Color(0xFF0E7C86), Color(0xFF6FD3DC), Color(0xFFDDEDEE), Color(0xFF2E4E4B)),
    Olive(Color(0xFF6B7F1F), Color(0xFFB7CC6A), Color(0xFFEAEDE0), Color(0xFF3E4C32)),
    Blue(Color(0xFF2866C4), Color(0xFF86B6FF), Color(0xFFE1EAF7), Color(0xFF334753)),
    Orange(Color(0xFFBF7300), Color(0xFFF0B14E), Color(0xFFF6EBDB), Color(0xFF4B462C)),
    Brick(Color(0xFFC2410C), Color(0xFFFFB68A), Color(0xFFF6E4DD), Color(0xFF4E4739)),
    Grey(Color(0xFF77847C), Color(0xFF83918A), Color(0xFFECEEED), Color(0xFF333F39)),
}

private val LocalAppColors = staticCompositionLocalOf { LightAppColors }

// ---------------------------------------------------------------------------------------------
// Typography
// ---------------------------------------------------------------------------------------------

/**
 * Text uses the system font (Roboto on Android). [display] is the face for screen and group
 * titles; the design uses Geologica (SIL OFL), pass it from the platform entry point once the font
 * files are in composeResources/font. Letter spacing is 0 everywhere: the Material 3 defaults
 * (0.25–0.5 sp) read too loose in Cyrillic.
 *
 * Titles that can take two lines (headlineMedium, headlineSmall, titleLarge, titleMedium) use
 * [LineBreak.Heading]: balanced lines, so a title never leaves one word alone on its last line
 * ("Оплатити рахунок / за інтернет", not "Оплатити рахунок за / інтернет"). The balanced strategy
 * works on Android 10+ (API 29); older versions fall back to the simple strategy (ADR-032).
 * Body text keeps the default. Short words at a line end are handled in the strings: uk and pl
 * strings put a no-break space (U+00A0) after one-letter words and after «не», «із», «зі»
 * (design/README.md §5 п. 25).
 */
private fun appTypography(display: FontFamily): Typography = Typography(
    // Screen title: "Сьогодні", "Вхідні".
    headlineMedium = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 30.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp,
        lineBreak = LineBreak.Heading,
    ),
    // Title of a sheet, a dialog or a pushed screen: "Резервна копія", "Перенести 1 прострочену".
    headlineSmall = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = 0.sp,
        lineBreak = LineBreak.Heading,
    ),
    // Task title in the details sheet.
    titleLarge = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
        lineBreak = LineBreak.Heading,
    ),
    // Day number in the week strip; title of an empty state (there lineHeight 24.sp).
    titleMedium = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.sp,
        lineBreak = LineBreak.Heading,
    ),
    // Group title: "Прострочені", "пн, 7 груд.".
    titleSmall = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    // Task title in a list. The Quick Add field and the value of a field in the details sheet have
    // their own variants in [AppTextStyles].
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.sp,
    ),
    // Screen subtitle, snackbar, "Додано: …", text of a dialog, menu items.
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    // Meta line of a task; label of a field in the details sheet.
    bodySmall = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.sp,
    ),
    // Buttons and chips.
    labelLarge = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    // Tab labels (the selected tab: [AppTextStyles.tabSelected]); weekday in the week strip, in lower case.
    labelMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.sp,
    ),
    // Smallest text (UX_SPEC §6).
    labelSmall = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.sp,
    ),
)

/**
 * Variants of the type scale used on the design boards (ADR-024). Each is one role of [Typography]
 * with one property changed; use these instead of `copy(...)` at the call site, so that every text
 * on screen is a named style. `node design/tools/audit.js` checks every text on the boards against
 * [Typography] and this list.
 *
 * The names do not reuse Material 3 Expressive's `*Emphasized` styles: material3 1.9.0 of this
 * project has no such members, and when a later version adds them, a member with the same name
 * would silently win over ours with other values.
 */
@Immutable
class AppTextStyles(t: Typography) {
    /** Value of a field in task details: [Typography.bodyLarge], Medium. */
    val fieldValue: TextStyle = t.bodyLarge.copy(fontWeight = FontWeight.Medium)

    /** "сьогодні" and the overdue date in a task's meta line: [Typography.bodySmall], Medium (README §5 п. 4). */
    val metaStrong: TextStyle = t.bodySmall.copy(fontWeight = FontWeight.Medium)

    /** Selected segment and the snackbar action: [Typography.labelLarge], Bold. */
    val labelStrong: TextStyle = t.labelLarge.copy(fontWeight = FontWeight.Bold)

    /** Label of the selected tab: [Typography.labelMedium], Bold. */
    val tabSelected: TextStyle = t.labelMedium.copy(fontWeight = FontWeight.Bold)

    /** Title of an empty state: [Typography.titleMedium] with 24 sp lines. */
    val emptyStateTitle: TextStyle = t.titleMedium.copy(lineHeight = 24.sp)

    /** The Quick Add field: [Typography.bodyLarge] with 30 sp lines, so token chips do not touch the next line. */
    val quickAddField: TextStyle = t.bodyLarge.copy(lineHeight = 30.sp)

    /** Inline code, URL schemes, error codes: [Typography.bodySmall] in a monospace face. */
    val code: TextStyle = t.bodySmall.copy(fontFamily = FontFamily.Monospace)

    /** The filter query field: [Typography.bodyMedium] in a monospace face. */
    val codeField: TextStyle = t.bodyMedium.copy(fontFamily = FontFamily.Monospace)
}

private val LocalAppTextStyles = staticCompositionLocalOf { AppTextStyles(Typography()) }

// ---------------------------------------------------------------------------------------------
// Shapes and sizes
// ---------------------------------------------------------------------------------------------

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(7.dp), // checkbox, Quick Add token
    small = RoundedCornerShape(10.dp), // chip, tab indicator
    medium = RoundedCornerShape(16.dp), // "Додати" button, cell of the week strip
    large = RoundedCornerShape(16.dp), // a card: one list group, a tile that stands alone, FAB (ADR-012)
    extraLarge = RoundedCornerShape(28.dp), // top of a bottom sheet
)

/**
 * Lists (ADR-012): one group of rows is one card ([ListGroup.Shape], colour `tile`); rows inside it
 * have no shape of their own and are separated by a 1 dp `outlineVariant` divider inset to the text
 * start ([ListGroup.TaskDividerInset] for task rows, [ListGroup.DividerInset] for others). A row in
 * keyboard focus draws its 3 dp ring inside the row, because the card would clip an outer ring.
 *
 * Task details (ADR-013) are one such card too: a row per field (date and time, deadline, reminder,
 * project) with a 20 dp leading icon, the field name above the value, a trailing chevron and
 * [PropertyRowMinHeight]; its divider starts at the text, [TaskDividerInset]. Priority is the last
 * part of the same card, under a divider inset by [DividerInset]. Subtasks are a list group like
 * any other, "Додати підзадачу" its last row.
 *
 * The priority segments 1–4 are drawn by the app, not by `SegmentedButton`: an unselected segment
 * has a 1.5 dp `outlineVariant` border on `tile` and labelLarge text, the selected one the
 * priority's container, a 1.5 dp border in the priority colour and [AppTextStyles.labelStrong] (ADR-018 п. 1, ADR-024). Set these colours explicitly.
 */
object ListGroup {
    val Shape: Shape = RoundedCornerShape(16.dp)
    val TaskDividerInset = 52.dp
    val DividerInset = 16.dp
    val DividerThickness = 1.dp
    val PropertyRowMinHeight = 64.dp
}

/**
 * Panels stacked with [Dimens.TileGap] between them, where each panel is a different control: the
 * date sheet (quick choices, calendar, time) and a warning banner under the title card of task
 * details. The outer corners of the stack are 16 dp, the corners between neighbours small. Lists,
 * task details included, use [ListGroup] instead (ADR-013).
 */
object TileShapes {
    private val Outer = 16.dp
    private val Inner = 6.dp

    val Single: Shape = RoundedCornerShape(Outer)
    val First: Shape = RoundedCornerShape(topStart = Outer, topEnd = Outer, bottomEnd = Inner, bottomStart = Inner)
    val Middle: Shape = RoundedCornerShape(Inner)
    val Last: Shape = RoundedCornerShape(topStart = Inner, topEnd = Inner, bottomEnd = Outer, bottomStart = Outer)

    /** The shape of tile [index] in a group of [count] tiles. */
    fun of(index: Int, count: Int): Shape = when {
        count <= 1 -> Single
        index == 0 -> First
        index == count - 1 -> Last
        else -> Middle
    }
}

object Dimens {
    /** Left and right margin of a screen and of a sheet. */
    val ScreenPadding = 12.dp

    /** Between tiles of a grid (not between rows of a list: those share one card, ADR-012). */
    val TileGap = 3.dp

    /** Between groups, and between the header and the first group. */
    val GroupGap = 12.dp

    /** Smallest touch target (UX_SPEC §6). */
    val MinTouchTarget = 48.dp

    /** The drawn checkbox inside its 48 dp target. */
    val Checkbox = 22.dp

    /** Checkbox border of priority 2 and 3. */
    val CheckboxBorder = 2.dp
    val CheckboxBorderPriority1 = 3.dp
    val CheckboxBorderPriority4 = 1.5.dp

    /** Indent of a subtask, per level. */
    val SubtaskIndent = 24.dp

    /** The "+" button: floats 16 dp above the bottom bar and from the edge; corner 16 dp and elevation level 3, as the M3 FAB (ADR-012). */
    val AddButton = 56.dp
    val AddButtonCorner = 16.dp
    val AddButtonMargin = 16.dp

    /** How far a row slides before a swipe action is taken; the icon sits in this strip. */
    val SwipeReveal = 96.dp

    /**
     * From this font scale up the bottom bar shows a label only under the selected tab and gives
     * that tab the spare width; the other tabs keep their icons and content descriptions.
     * "Nadchodzące" at 12 sp is 73 dp wide and a slot on a 360 dp screen is 86 dp.
     */
    const val BottomBarLabelsMaxFontScale = 1.15f

    /** A list should not grow wider than this on a wide screen (UX_SPEC §7). */
    val ListMaxWidth = 720.dp

    /** The list pane next to the task details on an expanded screen. */
    val ListPaneWidthWithDetail = 544.dp

    /**
     * Keyboard focus (ADR-007): a 3 dp ring in onSurface with a 2 dp gap in the background colour,
     * following the shape of the element. A selected row has a 2 dp primary border inside instead.
     * Hover and pressed: onSurface state layer at 8 % and 10 %.
     */
    val FocusRing = 3.dp
    val FocusRingGap = 2.dp

    /** Smallest text anywhere (Material 3 labelSmall). */
    val MinTextSize = 11.sp
}

// ---------------------------------------------------------------------------------------------
// Motion and haptics (ADR-009, ADR-010, artboard "Рух і виконання")
// ---------------------------------------------------------------------------------------------

/**
 * Durations and curves are the Material 3 motion tokens. Motion is used only where it explains a
 * change of state. With reduced motion (Android "Remove animations", Web and Desktop
 * prefers-reduced-motion) movement is dropped and the end state shows at once; fades may stay.
 */
object AppMotion {
    /** Checkbox fills and draws its tick (short3). */
    const val CompleteCheckMillis = 150

    /** The completed row collapses; rows below move up (medium2). Undo plays it backwards. */
    const val CompleteCollapseMillis = 300

    /*
     * Sheets (Quick Add, task details on a phone, date, project picker) have no durations here (ADR-011):
     * use ModalBottomSheet as is. It shows with the default spatial spring (damping 0.9, stiffness 700),
     * hides with the fast effects spring (1.0, 3800) and follows the predictive back gesture on its own
     * (scales to 48 dp narrower and 24 dp lower, anchored at the bottom). Back progress events need
     * Android 14 (API 34); predictive back is on by default, do not set enableOnBackInvokedCallback="false".
     * Before Android 14 the sheet just closes after Back.
     */

    /**
     * The details pane on an expanded screen fades; snackbar and FAB; a swipe released before the
     * threshold returns, a swipe past it leaves the edge; dragged rows settle (short4).
     */
    const val ShortMillis = 200

    /** Long press lifts a row for dragging, with elevation (short3). ADR-010. */
    const val DragLiftMillis = 150

    /** Switching bottom tabs; the last task of the day turns the list into «На сьогодні все»: fade through (medium2). */
    const val TabFadeThroughMillis = 300

    /** Next or previous day, week or month in Upcoming and Calendar: shared axis X with [Emphasized] (long1). ADR-011. */
    const val SharedAxisMillis = 450

    /** Shared axis X slide distance; the outgoing content fades out, the incoming fades in. */
    val SharedAxisSlide = 30.dp

    /** The «На сьогодні все» icon rises 8 dp and fades in after the fade through, [EmphasizedDecelerate] (medium4). ADR-011. */
    const val EmptyIconRiseMillis = 400

    /*
     * Haptics (ADR-009, ADR-010), android.view.HapticFeedbackConstants:
     *  - checkbox completes a task ............ CONFIRM (API 30+)
     *  - swipe crosses the threshold .......... GESTURE_THRESHOLD_ACTIVATE (API 34+)
     *  - swipe goes back before the threshold . GESTURE_THRESHOLD_DEACTIVATE (API 34+)
     *  - swipe released past the threshold .... nothing more; on API 30-33 a completing swipe gives CONFIRM
     *  - long press lifts a row to drag ....... DRAG_START (API 34+)
     * No haptics on API 26-29, Web and Desktop. No sound.
     */

    /** Movement within the screen. */
    val Standard: Easing = CubicBezierEasing(0.2f, 0f, 0f, 1f)

    /** Emphasized (M3 path easing), for shared axis. Compose's own token approximates it with [Standard]. */
    val Emphasized: Easing = PathEasing(
        Path().apply {
            moveTo(0f, 0f)
            cubicTo(0.05f, 0f, 0.133333f, 0.06f, 0.166666f, 0.4f)
            cubicTo(0.208333f, 0.82f, 0.25f, 1f, 1f, 1f)
        },
    )

    /** Entering the screen. */
    val EmphasizedDecelerate: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)

    /** Leaving the screen. */
    val EmphasizedAccelerate: Easing = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)
}

// ---------------------------------------------------------------------------------------------
// Theme
// ---------------------------------------------------------------------------------------------

/** Access to the colours outside Material 3 (`AppTheme.colors.tile`) and to [AppTextStyles] (`AppTheme.textStyles.fieldValue`). */
object AppTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current

    val textStyles: AppTextStyles
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTextStyles.current
}

/**
 * The theme of the whole app.
 *
 * @param darkTheme follows the system unless the user chose otherwise (settings, Ф6c).
 * @param displayFont the face for titles; the system font until Geologica is bundled.
 * @param dynamicColorScheme a Material You scheme from the platform (Android 12+, an option in
 *   settings, UX_SPEC §9); null — the own palette. Priority colours and the tile stay own either way.
 */
@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    displayFont: FontFamily = FontFamily.Default,
    dynamicColorScheme: ColorScheme? = null,
    content: @Composable () -> Unit,
) {
    val ownScheme = if (darkTheme) DarkColors else LightColors
    val appColors = if (darkTheme) DarkAppColors else LightAppColors
    val typography = remember(displayFont) { appTypography(displayFont) }
    val textStyles = remember(typography) { AppTextStyles(typography) }
    CompositionLocalProvider(LocalAppColors provides appColors, LocalAppTextStyles provides textStyles) {
        MaterialTheme(
            colorScheme = dynamicColorScheme ?: ownScheme,
            typography = typography,
            shapes = AppShapes,
            content = content,
        )
    }
}
