package app.strata3d.ui.theme

import android.content.Context
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** The cyan from the ReverseScan 3D logo. */
val BrandCyan = Color(0xFF2F80FF)

/** Text/icon colour used on top of [BrandCyan] (dark, for legible contrast on the bright cyan). */
val OnBrandCyan = Color(0xFF071426)

/*
 * Accent roles (both themes):
 * - primary = the brand cyan itself: switches, filled buttons, active toggles, selection icons.
 * - secondaryContainer / primaryContainer = a soft cyan tint: selected segments, tonal buttons (ruler, camera),
 *   the view rail's highlighted button.
 * - tertiary = accent *text* (see [accentText]). On light surfaces bright cyan text is hard to read (about 2.4:1),
 *   so light mode uses a deeper shade of the same cyan (about 4.6:1); dark mode uses the brand cyan.
 */
private val LightColors = lightColorScheme(
    primary = BrandCyan,
    onPrimary = OnBrandCyan,
    primaryContainer = Color(0xFFDCEBFF),
    onPrimaryContainer = Color(0xFF102A4D),
    secondary = Color(0xFF4A6267),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE6F0FF),
    onSecondaryContainer = Color(0xFF102A4D),
    tertiary = Color(0xFF1762C4),
    onTertiary = Color.White,
    inversePrimary = Color(0xFF8CB8FF),
    surfaceTint = BrandCyan,
    background = Color(0xFFF2F5FA),
    onBackground = Color(0xFF101827),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF101827),
    surfaceVariant = Color(0xFFE3EAF3),
    onSurfaceVariant = Color(0xFF42516A),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF8FAFD),
    surfaceContainer = Color(0xFFF1F5FA),
    surfaceContainerHigh = Color(0xFFEAF0F7),
    surfaceContainerHighest = Color(0xFFE2EAF4),
    outline = Color(0xFF6D7C91),
    outlineVariant = Color(0xFFCBD6E5),
)

private val DarkColors = darkColorScheme(
    primary = BrandCyan,
    onPrimary = OnBrandCyan,
    primaryContainer = Color(0xFF163D76),
    onPrimaryContainer = Color(0xFFDCEBFF),
    secondary = Color(0xFFB7C9E2),
    onSecondary = Color(0xFF13243D),
    secondaryContainer = Color(0xFF17345A),
    onSecondaryContainer = Color(0xFFD9E8FF),
    tertiary = BrandCyan,
    onTertiary = OnBrandCyan,
    inversePrimary = Color(0xFF1762C4),
    surfaceTint = BrandCyan,
    background = Color(0xFF080E1A),
    onBackground = Color(0xFFEAF1FC),
    surface = Color(0xFF111C2E),
    onSurface = Color(0xFFEAF1FC),
    surfaceVariant = Color(0xFF42516A),
    onSurfaceVariant = Color(0xFFCBD6E5),
    surfaceContainerLowest = Color(0xFF070D18),
    surfaceContainerLow = Color(0xFF0C1524),
    surfaceContainer = Color(0xFF111D30),
    surfaceContainerHigh = Color(0xFF17253B),
    surfaceContainerHighest = Color(0xFF1D2D46),
    outline = Color(0xFF7386A3),
    outlineVariant = Color(0xFF42516A),
)

/** Cyan for accent text: brand cyan on dark surfaces, a deeper (legible) shade of it on light ones. */
val ColorScheme.accentText: Color get() = tertiary

/** Text buttons in the accent text colour. */
@Composable
fun accentTextButtonColors(): ButtonColors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.accentText)

/** Whether the app is currently showing its dark theme (follows the in-app toggle, not just the system). */
val LocalDarkTheme = staticCompositionLocalOf { false }

@Composable
fun StrataTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalDarkTheme provides darkTheme) {
        MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors, content = content)
    }
}

/**
 * Stores the theme the user last picked with the sun/moon toggle. Until they pick one, the app follows
 * the system setting.
 */
class ThemePreferences(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences("strata3d_settings", Context.MODE_PRIVATE)

    /** `true` = dark, `false` = light, `null` = never chosen (follow the system). */
    fun savedDarkTheme(): Boolean? = when (prefs.getString(KEY_THEME, null)) {
        THEME_DARK -> true
        THEME_LIGHT -> false
        else -> null
    }

    fun saveDarkTheme(dark: Boolean) {
        prefs.edit().putString(KEY_THEME, if (dark) THEME_DARK else THEME_LIGHT).apply()
    }

    private companion object {
        const val KEY_THEME = "theme"
        const val THEME_DARK = "dark"
        const val THEME_LIGHT = "light"
    }
}
