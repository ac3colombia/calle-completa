package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.osm.surface.Surface
import de.westnordost.streetcomplete.resources.Res
import de.westnordost.streetcomplete.resources.surface_asphalt
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class MorePhotosTest {
    @Test fun `an option without more photos has none`() {
        assertEquals(emptyList(), morePhotosOf(Surface.TILES))
        assertEquals(emptyList(), morePhotosOf("anything"))
        assertEquals(emptyList(), morePhotosOf(null))
    }

    @Test fun `an option with more photos has several different ones`() {
        assertTrue(itemsWithMorePhotos.isNotEmpty())
        for (item in itemsWithMorePhotos) {
            val photos = morePhotosOf(item)
            assertTrue(photos.size > 1, "$item")
            assertEquals(photos.size, photos.toSet().size, "$item")
        }
    }

    @Test fun `the first photo is the one of the button`() {
        assertEquals(Res.drawable.surface_asphalt, morePhotosOf(Surface.ASPHALT).first())
    }

    @Test fun `stepping through the photos wraps around`() {
        assertEquals(1, stepPhotoIndex(0, +1, 3))
        assertEquals(0, stepPhotoIndex(2, +1, 3))
        assertEquals(2, stepPhotoIndex(0, -1, 3))
        assertEquals(0, stepPhotoIndex(0, +1, 1))
        assertEquals(0, stepPhotoIndex(0, -1, 0))
    }
}
