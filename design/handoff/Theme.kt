package io.github.yozh150991.todo.ui

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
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
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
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
 *  - selected row on wide screens ......... secondaryContainer
 *  - swipe right (complete) ............... primary / onPrimary
 *  - swipe left (schedule) ................ primaryContainer / onPrimaryContainer
 *  - priority .............................. AppTheme.colors.priority*, on the checkbox only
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
    val priority3: Color,
    val priority4: Color,
)

private val LightAppColors = AppColors(
    tile = Color(0xFFFFFFFF),
    priority1 = Color(0xFFB3261E),
    priority1Container = Color(0xFFFBDAD5),
    onPriority1Container = Color(0xFF8C1D18),
    priority2 = Color(0xFFBF7300),
    priority2Container = Color(0xFFFBEACB),
    priority3 = Color(0xFF2866C4),
    priority4 = Color(0xFF77847C),
)

private val DarkAppColors = AppColors(
    tile = Color(0xFF1C2822),
    priority1 = Color(0xFFFFB4AB),
    priority1Container = Color(0xFF5C1A14),
    onPriority1Container = Color(0xFFFFDAD5),
    priority2 = Color(0xFFF0B14E),
    priority2Container = Color(0xFF40300C),
    priority3 = Color(0xFF86B6FF),
    priority4 = Color(0xFF83918A),
)

private val LocalAppColors = staticCompositionLocalOf { LightAppColors }

// ---------------------------------------------------------------------------------------------
// Typography
// ---------------------------------------------------------------------------------------------

/**
 * Text uses the system font (Roboto on Android). [display] is the face for screen and group
 * titles; the design uses Geologica (SIL OFL), pass it from the platform entry point once the font
 * files are in composeResources/font. Letter spacing is 0 everywhere: the Material 3 defaults
 * (0.25–0.5 sp) read too loose in Cyrillic.
 */
private fun appTypography(display: FontFamily): Typography = Typography(
    // Screen title: "Сьогодні", "Вхідні".
    headlineMedium = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 30.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp,
    ),
    // Title of a sheet, a dialog or a pushed screen: "Резервна копія", "Перенести 1 прострочену".
    headlineSmall = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = 0.sp,
    ),
    // Task title in the details sheet.
    titleLarge = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
    ),
    // Day number in the week strip; title of an empty state (there lineHeight 24.sp).
    titleMedium = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.sp,
    ),
    // Group title: "Прострочені", "пн, 7 груд.".
    titleSmall = TextStyle(
        fontFamily = display,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    // Task title in a list; the Quick Add field; value of a field in the details sheet (there with
    // FontWeight.Medium).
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
    // Tab labels (FontWeight.Bold on the selected tab); weekday in the week strip, in lower case.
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

// ---------------------------------------------------------------------------------------------
// Shapes and sizes
// ---------------------------------------------------------------------------------------------

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(7.dp), // checkbox, Quick Add token
    small = RoundedCornerShape(10.dp), // chip, tab indicator
    medium = RoundedCornerShape(16.dp), // "Додати" button, cell of the week strip
    large = RoundedCornerShape(20.dp), // a tile that stands alone
    extraLarge = RoundedCornerShape(28.dp), // top of a bottom sheet
)

/**
 * Tiles of one group are stacked with [Dimens.TileGap] between them: the outer corners of the
 * group are large, the corners between neighbours small.
 */
object TileShapes {
    private val Outer = 20.dp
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

    /** Between tiles of one group. */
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

    /** The "+" button: floats 16 dp above the bottom bar and from the edge; corner 18 dp. */
    val AddButton = 56.dp
    val AddButtonCorner = 18.dp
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

    /** A sheet (Quick Add, task details) enters from the bottom (medium4). */
    const val SheetEnterMillis = 400

    /**
     * A sheet leaves; the details pane on an expanded screen fades; snackbar and FAB; a swipe released
     * before the threshold returns, a swipe past it leaves the edge; dragged rows settle (short4).
     */
    const val ShortMillis = 200

    /** Long press lifts a row for dragging, with elevation (short3). ADR-010. */
    const val DragLiftMillis = 150

    /** Switching bottom tabs: fade through (medium2). */
    const val TabFadeThroughMillis = 300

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

    /** Entering the screen. */
    val EmphasizedDecelerate: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)

    /** Leaving the screen. */
    val EmphasizedAccelerate: Easing = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)
}

// ---------------------------------------------------------------------------------------------
// Theme
// ---------------------------------------------------------------------------------------------

/** Access to the colours outside Material 3: `AppTheme.colors.tile`. */
object AppTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current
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
    CompositionLocalProvider(LocalAppColors provides appColors) {
        MaterialTheme(
            colorScheme = dynamicColorScheme ?: ownScheme,
            typography = appTypography(displayFont),
            shapes = AppShapes,
            content = content,
        )
    }
}
