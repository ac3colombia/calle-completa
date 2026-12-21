package co.org.ac3.callecompleta

import de.westnordost.streetcomplete.osm.Tags

/* Ported from SCEE (https://github.com/Helium314/SCEE) by Helium314 and contributors, GPL-3.0:
   optional free-text description of the wheelchair accessibility. */

/** The suffixes of the `wheelchair:description` keys offered for input: one for each official
 *  language of the country, English and the one without a language. */
fun getWheelchairDescriptionKeySuffixes(officialLanguages: List<String>): List<String> =
    (officialLanguages.map { ":$it" } + ":en" + "").distinct()

/** Sets or removes the `wheelchair:description` tags. The keys of [descriptions] are the key
 *  suffixes, i.e. ":es", ":en" or "" for no language. Blank descriptions remove the tag. */
fun Tags.applyWheelchairDescriptions(descriptions: Map<String, String>?) {
    descriptions?.forEach { (suffix, description) ->
        val key = "wheelchair:description$suffix"
        if (description.isBlank()) {
            if (containsKey(key)) remove(key)
        } else {
            this[key] = description.trim()
        }
    }
}
