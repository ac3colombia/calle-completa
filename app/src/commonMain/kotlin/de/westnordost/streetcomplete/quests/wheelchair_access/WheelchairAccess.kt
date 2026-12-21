package de.westnordost.streetcomplete.quests.wheelchair_access

/** [updatedDescriptions] (Calle Completa, ported from SCEE): the `wheelchair:description` texts by
 *  key suffix entered in the form, set anew each time an answer is given. */
enum class WheelchairAccess(val osmValue: String, var updatedDescriptions: Map<String, String>? = null) {
    YES("yes"),
    LIMITED("limited"),
    NO("no"),
}
