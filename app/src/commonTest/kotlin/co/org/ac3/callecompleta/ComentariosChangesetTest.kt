package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.ApplicationConstants
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ComentariosChangesetTest {
    @Test fun `traduce los comentarios conocidos`() {
        assertEquals(
            "Indicar la superficie de los andenes (aceras)",
            comentarioEnEspanol("Specify sidewalk surfaces")
        )
    }

    @Test fun `usa el comentario general si no hay traducción`() {
        assertEquals(COMENTARIO_GENERAL, comentarioEnEspanol("Something new"))
    }

    @Test fun `caben en una etiqueta de OSM con el hashtag`() {
        val extra = ApplicationConstants.HASHTAGS.joinToString(" ").length + 1
        assertTrue(COMENTARIOS.values.all {
            it.length + extra <= ApplicationConstants.MAX_OSM_TAG_VALUE_LENGTH
        })
    }
}
