package de.westnordost.streetcomplete.ui.theme

import androidx.compose.material.Colors
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color

/* Colors as they could be found on (illustrations of) traffic signs. */
object TrafficSignColor {
    val Red = Color(0xffc1121c)
    val Blue = Color(0xff2255bb)
    val Green = Color(0xff008351)
    val Yellow = Color(0xffffd520)
    val Brown = Color(0xff73411f)
    val White = Color(0xffffffff)
    val Black = Color(0xff000000)
    val GrayA = Color(0xff8e9291)
    val GrayB = Color(0xff4f5250)
}

fun trafficSignContentColorFor(color: Color): Color = when (color) {
    TrafficSignColor.White, TrafficSignColor.Yellow -> TrafficSignColor.Black
    else -> TrafficSignColor.White
}

/* Colors for the teams in team mode.  */
val TeamColors = arrayOf(
    Color(0xfff44336),
    Color(0xff529add),
    Color(0xFFFBC02D),
    Color(0xffca72e2),
    Color(0xff9bbe55),
    Color(0xfff4900c),
    Color(0xff9aa0ad),
    Color(0xff6390a0),
    Color(0xffa07a43),
    Color(0xff494EAD),
    Color(0xffAA335D),
    Color(0xff655555),
)

val Color.Companion.GrassGreen get() = Color(0xff80b158)
val Color.Companion.GrassGray get() = Color(0xff888888)
val Color.Companion.LeafGreen get() = Color(0xff006a00)

val Color.Companion.Location get() = Color(0xff536dfe)
val Color.Companion.GeometryMarker get() = Color(0xffD140D0)
val Color.Companion.Recording get() = Color(0xfffe1616)

// Calle Completa: colores de la identidad de AC3 (azul #001487, coral #FF6B5D, noche #000B45).
// El coral de marca no contrasta lo suficiente con el blanco, por eso en el tema claro se usa un
// tono más oscuro, y en el oscuro un azul claro en lugar del azul de marca.
val LightColors = lightColors(
    primary = Color(0xff001487), // azul AC3
    primaryVariant = Color(0xff000B45), // noche AC3
    secondary = Color(0xffD63F31), // coral AC3 oscurecido
    secondaryVariant = Color(0xffB83226),
    onPrimary = Color.White,
    onSecondary = Color.White
)

val DarkColors = darkColors(
    primary = Color(0xff9DACF2), // azul AC3 aclarado
    primaryVariant = Color(0xffB4BEE6),
    secondary = Color(0xffFF6B5D), // coral AC3
    secondaryVariant = Color(0xffFF8A7E),
    onPrimary = Color(0xff000B45),
    onSecondary = Color(0xff000B45)
)

val Colors.divider @ReadOnlyComposable @Composable get() =
    onSurface.copy(alpha = 0.12f)

val Colors.surfaceContainer @ReadOnlyComposable @Composable get() =
    if (isLight) Color(0xfff0f0f0) else Color(0xff0f0f0f)

// use lighter tones (200) for increased contrast with dark background

val Colors.logVerbose @ReadOnlyComposable @Composable get() =
    if (isLight) Color(0xff666666) else Color(0xff999999)

val Colors.logDebug @ReadOnlyComposable @Composable get() =
    if (isLight) Color(0xff2196f3) else Color(0xff90caf9)

val Colors.logInfo @ReadOnlyComposable @Composable get() =
    if (isLight) Color(0xff4caf50) else Color(0xffa5d6a7)

val Colors.logWarning @ReadOnlyComposable @Composable get() =
    if (isLight) Color(0xffff9800) else Color(0xffffcc80)

val Colors.logError @ReadOnlyComposable @Composable get() =
    if (isLight) Color(0xfff44336) else Color(0xffef9a9a)
