package co.org.ac3.callecompleta

/** Name of a language as shown in lists, i.e. with the first letter in upper case: many languages
 *  write their own name in lower case ("español", "français"), which looks untidy in a list. */
fun capitalizeLanguageName(name: String): String =
    name.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
