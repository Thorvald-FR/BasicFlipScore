package io.github.thorvald_fr.basicflipscore.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Fixed brand swatches: always the same vivid hue in both modes. Used only for self-contained
// fill+text combos (a button/chip's own background with a fixed, already-contrasting text
// color drawn on top of it) or purely decorative shapes (logo, sparkles) — never as text drawn
// directly over the page background, which is why they're safe to leave mode-independent.
val Ink = Color(0xFF14121A)
val Chalk = Color(0xFFF4EFE6)
val CardRed = Color(0xFFE8483C)
val CardYellow = Color(0xFFF2B705)
val CardTeal = Color(0xFF1FA6A0)
val CardOrange = Color(0xFFF2780C)

val RoundColors = listOf(CardRed, CardTeal, CardOrange, CardYellow)

// Dark mode page tokens.
private val DarkSurface = Color(0xFF1E1B26)
private val DarkSurfaceAlt = Color(0xFF272230)
private val DarkChalkDim = Color(0xFF8A8591)

// Light mode page tokens — a warm paper background rather than stark white, with a deepened
// gold (not the bright CardYellow swatch) wherever the accent is used as *text*, since bright
// yellow text has poor contrast on a light background.
private val LightPaper = Color(0xFFF6F2EA)
private val LightSurface = Color(0xFFEFEAE1)
private val LightInkText = Color(0xFF241F2B)
private val LightDim = Color(0xFF6E6878)
private val LightGoldText = Color(0xFFA6790A)

private val Flip7DarkColorScheme = darkColorScheme(
    primary = CardYellow,
    onPrimary = Ink,
    secondary = CardTeal,
    onSecondary = Ink,
    tertiary = CardOrange,
    onTertiary = Ink,
    background = Ink,
    onBackground = Chalk,
    surface = DarkSurface,
    onSurface = Chalk,
    surfaceVariant = DarkSurfaceAlt,
    onSurfaceVariant = DarkChalkDim,
    outline = DarkChalkDim,
    outlineVariant = DarkSurface,
    error = CardRed,
    onError = Chalk,
)

private val Flip7LightColorScheme = lightColorScheme(
    primary = LightGoldText,
    onPrimary = LightPaper,
    secondary = CardTeal,
    onSecondary = LightPaper,
    tertiary = CardOrange,
    onTertiary = LightPaper,
    background = LightPaper,
    onBackground = LightInkText,
    surface = LightSurface,
    onSurface = LightInkText,
    surfaceVariant = LightSurface,
    onSurfaceVariant = LightDim,
    outline = LightDim,
    outlineVariant = Color(0xFFDED7C9),
    error = CardRed,
    onError = LightPaper,
)

// No explicit `color` here on purpose: baking a literal color into a shared TextStyle makes it
// win over any component's own content color (e.g. a stock TextButton or DropdownMenuItem),
// which is exactly what made the dialog's "Close" button render dark-on-dark. Leaving color
// unspecified lets every Text — ours (which always passes its own `color =`) and Material's
// defaults alike — resolve through the active color scheme instead.
private val Flip7Typography = Typography(
    // Used only for the app title next to the logo (Logo.kt). Sized down from the Material
    // default scale so "Basic Flip Score" (longer than the old "Flip 7") still fits on one
    // line next to the logo icon and the overflow menu on a 360dp-wide screen.
    displayLarge = TextStyle(
        fontWeight = FontWeight.Black,
        fontSize = 22.sp,
        letterSpacing = (-0.5).sp,
    ),
    headlineMedium = TextStyle(
        fontWeight = FontWeight.Black,
        fontSize = 26.sp,
        letterSpacing = (-0.25).sp,
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
    ),
)

@Composable
fun Flip7ScoreTheme(content: @Composable () -> Unit) {
    val colorScheme = if (isSystemInDarkTheme()) Flip7DarkColorScheme else Flip7LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Flip7Typography,
        content = content,
    )
}
