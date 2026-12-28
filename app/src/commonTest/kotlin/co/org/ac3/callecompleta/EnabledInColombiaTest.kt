package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.data.osm.osmquests.OsmElementQuestType
import de.westnordost.streetcomplete.quests.building_entrance_reference.AddEntranceReference
import de.westnordost.streetcomplete.quests.cycleway.AddCyclewayDirection
import de.westnordost.streetcomplete.quests.fire_hydrant_diameter.AddFireHydrantDiameter
import de.westnordost.streetcomplete.quests.fire_hydrant_ref.AddFireHydrantRef
import de.westnordost.streetcomplete.quests.firewood.AddFirewood
import de.westnordost.streetcomplete.quests.fuel_service.AddFuelSelfService
import de.westnordost.streetcomplete.quests.moped.AddMopedAccess
import de.westnordost.streetcomplete.quests.payment.AddAcceptsCash
import de.westnordost.streetcomplete.quests.postbox_collection_times.AddPostboxCollectionTimes
import de.westnordost.streetcomplete.quests.postbox_ref.AddPostboxRef
import de.westnordost.streetcomplete.quests.summit.AddSummitRegister
import de.westnordost.streetcomplete.util.countryboundaries.AllCountries
import de.westnordost.streetcomplete.util.countryboundaries.AllCountriesExcept
import de.westnordost.streetcomplete.util.countryboundaries.NoCountriesExcept
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** The question types that StreetComplete does not show in Colombia are shown in Calle Completa */
class EnabledInColombiaTest {
    private fun isEnabledInColombia(questType: OsmElementQuestType<*>): Boolean =
        when (val countries = questType.enabledInCountries) {
            AllCountries -> true
            is AllCountriesExcept -> "CO" !in countries.exceptions
            is NoCountriesExcept -> "CO" in countries.exceptions
        }

    @Test fun `question types formerly not shown in Colombia are enabled there`() {
        val questTypes = listOf(
            AddEntranceReference(), AddFireHydrantRef(), AddFireHydrantDiameter(),
            AddPostboxCollectionTimes(), AddPostboxRef(), AddAcceptsCash(), AddMopedAccess(),
            AddCyclewayDirection(), AddFuelSelfService(), AddFirewood(),
        )
        for (questType in questTypes) {
            assertTrue(isEnabledInColombia(questType), questType.name)
        }
    }

    @Test fun `the question about summit registers is not shown in Colombia`() {
        assertFalse(isEnabledInColombia(AddSummitRegister()))
    }
}
