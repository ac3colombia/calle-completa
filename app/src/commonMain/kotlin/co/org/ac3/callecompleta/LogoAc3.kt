package co.org.ac3.callecompleta

import androidx.compose.foundation.Image
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_logo_color
import de.westnordost.streetcomplete.resources.ac3_logo_negativo
import org.jetbrains.compose.resources.painterResource

/** Logo de AC3 (https://github.com/ac3colombia/marca). Es marca de la asociación: no lo cubre la
 *  licencia libre del código. Se usa sin modificar: versión de color en fondos claros y versión
 *  en negativo en fondos oscuros, como pide la guía de marca. */
@Composable
fun LogoAc3(modifier: Modifier = Modifier) {
    val logo = if (MaterialTheme.colors.isLight) Res.drawable.ac3_logo_color else Res.drawable.ac3_logo_negativo
    Image(
        painter = painterResource(logo),
        contentDescription = "AC3, Asociación de Cartografía Colaborativa de Colombia",
        modifier = modifier
    )
}
