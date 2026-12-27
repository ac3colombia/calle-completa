package co.org.ac3.callecompleta

/** Names of the question types of StreetComplete that are left out of Calle Completa because what
 *  they ask about does not exist in Colombia: the royal cypher on British postboxes, the kinds of
 *  Italian police and the grit bins for snow. */
val QUESTS_NOT_IN_CALLE_COMPLETA = setOf(
    "AddPostboxRoyalCypher",
    "AddPoliceType",
    "AddGritBinSeasonal",
)

fun isQuestInCalleCompleta(questTypeName: String): Boolean =
    questTypeName !in QUESTS_NOT_IN_CALLE_COMPLETA
