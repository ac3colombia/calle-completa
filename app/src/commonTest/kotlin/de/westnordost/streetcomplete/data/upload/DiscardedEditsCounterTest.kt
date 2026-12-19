package de.westnordost.streetcomplete.data.upload

import de.westnordost.streetcomplete.testutils.p
import kotlin.test.Test
import kotlin.test.assertEquals

class DiscardedEditsCounterTest {
    @Test fun `starts at zero`() {
        assertEquals(0, DiscardedEditsCounter().count.value)
    }

    @Test fun `counts discarded edits`() {
        val counter = DiscardedEditsCounter()
        counter.onDiscarded("AddSidewalk", p())
        counter.onDiscarded("AddPathSurface", p())
        assertEquals(2, counter.count.value)
    }

    @Test fun `uploaded edits, errors and upload start or end do not count`() {
        val counter = DiscardedEditsCounter()
        counter.onStarted()
        counter.onUploaded("AddSidewalk", p())
        counter.onError(Exception())
        counter.onFinished()
        assertEquals(0, counter.count.value)
    }

    @Test fun `a new upload does not hide edits discarded before`() {
        val counter = DiscardedEditsCounter()
        counter.onDiscarded("AddSidewalk", p())
        counter.onFinished()
        counter.onStarted()
        assertEquals(1, counter.count.value)
    }

    @Test fun `acknowledging resets the count`() {
        val counter = DiscardedEditsCounter()
        counter.onDiscarded("AddSidewalk", p())
        counter.acknowledge()
        assertEquals(0, counter.count.value)
    }
}
