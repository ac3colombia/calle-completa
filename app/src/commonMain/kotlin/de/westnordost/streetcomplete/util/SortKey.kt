package de.westnordost.streetcomplete.util

/** Calle Completa: key for sorting names the way a reader expects in Spanish and most languages
 *  written in Latin script: ignoring case and accents, so that "Árabe" sorts next to "Alemán"
 *  and not after "Z". Characters outside of the table are left as they are. */
fun String.toSortKey(): String = buildString(length) {
    for (c in this@toSortKey.lowercase()) {
        append(SORT_KEY_REPLACEMENTS[c] ?: c.toString())
    }
}

private val SORT_KEY_REPLACEMENTS: Map<Char, String> = buildMap {
    fun put(chars: String, replacement: String) { for (c in chars) put(c, replacement) }
    put("áàâäãåā", "a")
    put("éèêëēėę", "e")
    put("íìîïī", "i")
    put("óòôöõøō", "o")
    put("úùûüū", "u")
    put("ñń", "n")
    put("çćč", "c")
    put("šś", "s")
    put("žźż", "z")
    put("ýÿ", "y")
    put("ł", "l")
    put("ß", "ss")
    put("æ", "ae")
    put("œ", "oe")
}
