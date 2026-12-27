package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.quests.grit_bin_seasonal.AddGritBinSeasonal
import de.westnordost.streetcomplete.quests.police_type.AddPoliceType
import de.westnordost.streetcomplete.quests.postbox_royal_cypher.AddPostboxRoyalCypher
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HiddenQuestsTest {
    @Test fun `questions that do not apply to Colombia are left out`() {
        assertFalse(isQuestInCalleCompleta(AddPostboxRoyalCypher().name))
        assertFalse(isQuestInCalleCompleta(AddPoliceType().name))
        assertFalse(isQuestInCalleCompleta(AddGritBinSeasonal().name))
    }

    @Test fun `other questions stay`() {
        assertTrue(isQuestInCalleCompleta(AddRaisedCrossing().name))
        assertTrue(isQuestInCalleCompleta("AddKerbHeight"))
    }
}
