package co.org.ac3.callecompleta

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface as MaterialSurface
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import de.westnordost.streetcomplete.osm.surface.Surface
import de.westnordost.streetcomplete.resources.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** Photos to show for an option of a question in addition to the one in its button, the one of
 *  the button first. The key is the option itself (e.g. the surface).
 *
 *  This is where the photos of Bogotá are to be added. Until they are there, the surfaces that
 *  already come with several photos (taken for the question about their quality) use those. */
private val MORE_PHOTOS: Map<Any, List<DrawableResource>> = mapOf(
    Surface.ASPHALT to listOf(
        Res.drawable.surface_asphalt,
        Res.drawable.surface_asphalt_excellent,
        Res.drawable.surface_asphalt_good,
        Res.drawable.surface_asphalt_intermediate,
        Res.drawable.surface_asphalt_bad,
        Res.drawable.surface_asphalt_very_bad,
    ),
    Surface.CONCRETE to listOf(
        Res.drawable.surface_concrete,
        Res.drawable.surface_concrete_excellent,
        Res.drawable.surface_concrete_good,
        Res.drawable.surface_concrete_intermediate,
        Res.drawable.surface_concrete_bad,
        Res.drawable.surface_concrete_very_bad,
    ),
    Surface.PAVING_STONES to listOf(
        Res.drawable.surface_paving_stones,
        Res.drawable.surface_paving_stones_excellent,
        Res.drawable.surface_paving_stones_good,
        Res.drawable.surface_paving_stones_intermediate,
        Res.drawable.surface_paving_stones_bad,
        Res.drawable.surface_paving_stones_very_bad,
    ),
    Surface.SETT to listOf(
        Res.drawable.surface_sett,
        Res.drawable.surface_sett_good,
        Res.drawable.surface_sett_intermediate,
        Res.drawable.surface_sett_bad,
        Res.drawable.surface_sett_very_bad,
    ),
    Surface.COMPACTED to listOf(
        Res.drawable.surface_compacted,
        Res.drawable.surface_compacted_good,
        Res.drawable.surface_compacted_intermediate,
        Res.drawable.surface_compacted_bad,
        Res.drawable.surface_compacted_very_bad,
    ),
)

/** The photos to show for the option [item] of a question when the user asks for more of them.
 *  Empty if there is only the one in its button. */
fun morePhotosOf(item: Any?): List<DrawableResource> =
    MORE_PHOTOS[item]?.takeIf { it.size > 1 }.orEmpty()

/** All options that have more photos */
internal val itemsWithMorePhotos: Set<Any> get() = MORE_PHOTOS.keys

/** Index of the photo shown after going [step] photos forward (or back, if negative) from the
 *  photo at [index] of [count] photos. After the last one comes the first again. */
fun stepPhotoIndex(index: Int, step: Int, count: Int): Int =
    if (count <= 0) 0 else ((index + step) % count + count) % count

/** Shows [content] (the button of an option of a question) and, if there are more photos for
 *  that option, a "+" in its corner that opens them. */
@Composable
fun <I> WithMorePhotos(item: I, content: @Composable () -> Unit) {
    val photos = remember(item) { morePhotosOf(item) }
    if (photos.isEmpty()) {
        content()
        return
    }
    var showPhotos by remember { mutableStateOf(false) }
    val description = stringResource(Res.string.ac3_more_photos)
    Box {
        content()
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .clickable { showPhotos = true }
                .padding(4.dp)
                .size(28.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colors.surface.copy(alpha = 0.9f))
                .semantics { contentDescription = description },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "+",
                color = MaterialTheme.colors.onSurface,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.subtitle1,
            )
        }
    }
    if (showPhotos) {
        MorePhotosDialog(photos = photos, onDismissRequest = { showPhotos = false })
    }
}

/** Dialog that shows [photos] one at a time, with buttons to go to the previous and next one */
@Composable
private fun MorePhotosDialog(photos: List<DrawableResource>, onDismissRequest: () -> Unit) {
    var index by remember { mutableStateOf(0) }
    Dialog(onDismissRequest = onDismissRequest) {
        MaterialSurface(shape = MaterialTheme.shapes.medium) {
            Column(
                modifier = Modifier.padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Image(
                    painter = painterResource(photos[index]),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.medium)
                        .clickable { index = stepPhotoIndex(index, +1, photos.size) },
                    contentScale = ContentScale.FillWidth,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TextButton(onClick = { index = stepPhotoIndex(index, -1, photos.size) }) {
                        Text("◀")
                    }
                    Text("${index + 1} / ${photos.size}")
                    TextButton(onClick = { index = stepPhotoIndex(index, +1, photos.size) }) {
                        Text("▶")
                    }
                }
                TextButton(onClick = onDismissRequest) {
                    Text(stringResource(Res.string.ok))
                }
            }
        }
    }
}
