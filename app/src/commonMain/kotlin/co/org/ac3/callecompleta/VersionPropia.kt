package co.org.ac3.callecompleta

/** Title under which the given version of the app is listed in the changelog.
 *
 *  Calle Completa's versions are named like the StreetComplete version they are based on plus an
 *  own suffix, e.g. "65.1-cc2612g". Debug builds additionally carry the git revision they were
 *  built from, e.g. "65.1-cc2612g (git 1a2b3c4)", which is not part of the changelog title. */
fun changelogTitleOfVersion(versionName: String): String =
    "v" + versionName.substringBefore(" (git ").trim()
