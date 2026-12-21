package co.org.ac3.callecompleta

/** Spanish translations of the free-text credit lines StreetComplete ships in English only
 *  (credits_projects.yml and credits_art.yml). Lines without a translation are shown unchanged, so
 *  that a line added upstream is never lost. */
private val SPANISH_CREDIT_LINES = mapOf(
    "Jannik Vieten (<a href=\"https://github.com/exploide/\">exploide</a>) created the photo upload service for StreetComplete" to
        "Jannik Vieten (<a href=\"https://github.com/exploide/\">exploide</a>) creó el servicio de subida de fotos de StreetComplete",
    "<a href=\"https://github.com/ENT8R/\">ENT8R</a> created the original map stylesheet for StreetComplete" to
        "<a href=\"https://github.com/ENT8R/\">ENT8R</a> creó el estilo original del mapa de StreetComplete",
    "Most achievement graphics by Judith Gastell (<a href='https://www.artstation.com/melusine'>melusine</a>) and Sanja Dimitrijevic (<a href='https://www.artstation.com/modesty031'>modesty031</a>)" to
        "La mayoría de las ilustraciones de los logros son de Judith Gastell (<a href='https://www.artstation.com/melusine'>melusine</a>) y Sanja Dimitrijevic (<a href='https://www.artstation.com/modesty031'>modesty031</a>)",
    "Most graphics by Tobias Zwick and various contributors, see the <a href='https://github.com/streetcomplete/StreetComplete/blob/master/res/graphics/authors.txt'>complete list on GitHub</a>." to
        "La mayoría de los gráficos son de Tobias Zwick y de varios colaboradores; mira la <a href='https://github.com/streetcomplete/StreetComplete/blob/master/res/graphics/authors.txt'>lista completa en GitHub</a>.",
)

/** Returns the credit line in the given language if a translation exists, otherwise unchanged. */
fun translateCreditLine(line: String, language: String): String =
    if (language == "es") SPANISH_CREDIT_LINES[line.trim()] ?: line else line
