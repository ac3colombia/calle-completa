package co.org.ac3.callecompleta

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.ac3_ai_button
import de.westnordost.streetcomplete.resources.ac3_ai_simulated_note
import de.westnordost.streetcomplete.resources.ac3_ai_thinking
import de.westnordost.streetcomplete.resources.ic_add_photo_24
import de.westnordost.streetcomplete.ui.util.photo.createPhotoPlatformFile
import de.westnordost.streetcomplete.ui.util.photo.rememberHasCamera
import de.westnordost.streetcomplete.ui.util.photo.rememberTakePhotoLauncher
import io.github.vinceglb.filekit.path
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.io.files.FileSystem
import kotlinx.io.files.Path
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

/** Botón de cámara con IA SIMULADA (prueba 05): sirve para ensayar el flujo «tomar foto, la IA
 *  propone, la persona confirma» sin servidor y sin costo.
 *
 *  La foto NO se analiza ni se envía a ningún lado: se borra del teléfono apenas se toma. La
 *  sugerencia es una de las [opciones] escogida al azar; la persona siempre debe confirmarla con
 *  el botón de aceptar del formulario, como cualquier otra respuesta. */
@Composable
fun <I> BotonIaSimulada(
    opciones: List<I>,
    onSugerencia: (I) -> Unit,
    modifier: Modifier = Modifier,
    fileSystem: FileSystem = koinInject(),
) {
    if (opciones.isEmpty()) return

    val hayCamara = rememberHasCamera()
    val scope = rememberCoroutineScope()
    var rutaFoto by rememberSaveable { mutableStateOf<String?>(null) }
    var pensando by remember { mutableStateOf(false) }
    var sugerida by rememberSaveable { mutableStateOf(false) }

    fun sugerir() {
        scope.launch {
            pensando = true
            delay(1200)
            onSugerencia(opciones.random())
            pensando = false
            sugerida = true
        }
    }

    val tomarFoto = rememberTakePhotoLauncher { archivo ->
        val ruta = rutaFoto
        rutaFoto = null
        if (ruta != null) {
            // la foto no se usa en esta versión: se borra de inmediato
            scope.launch(Dispatchers.IO) { fileSystem.delete(Path(ruta), mustExist = false) }
        }
        if (archivo != null) sugerir()
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        OutlinedButton(
            onClick = {
                if (hayCamara) {
                    val archivo = createPhotoPlatformFile()
                    rutaFoto = archivo.path
                    tomarFoto(archivo)
                } else {
                    sugerir()
                }
            },
            enabled = !pensando,
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (pensando) {
                    CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                    Text(stringResource(Res.string.ac3_ai_thinking))
                } else {
                    // "IA" badge so that it is clear the camera asks the AI for a suggestion
                    Text(
                        text = "IA",
                        modifier = Modifier
                            .border(
                                width = 1.5.dp,
                                color = androidx.compose.material.LocalContentColor.current,
                                shape = androidx.compose.foundation.shape.RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 4.dp),
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                        style = MaterialTheme.typography.caption,
                    )
                    Icon(painterResource(Res.drawable.ic_add_photo_24), null)
                    Text(stringResource(Res.string.ac3_ai_button))
                }
            }
        }
        if (sugerida) {
            Text(
                text = stringResource(Res.string.ac3_ai_simulated_note),
                style = MaterialTheme.typography.caption,
            )
        }
    }
}
