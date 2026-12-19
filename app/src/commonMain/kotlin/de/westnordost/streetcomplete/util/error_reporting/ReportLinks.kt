package de.westnordost.streetcomplete.util.error_reporting

import io.ktor.http.encodeURLParameter

/** Calle Completa: links for reporting a problem with the technical context already filled in.
 *
 *  Only the app version, the device model with its Android version and the app language are
 *  included. Nothing that identifies the person or their location: GitHub issues are public. */
object ReportLinks {

    fun technicalInfo(version: String, device: String, language: String): String =
        "Calle Completa: v$version\nDispositivo: $device\nIdioma: $language"

    fun body(version: String, device: String, language: String): String =
        "Describe aquí qué pasó y qué esperabas que pasara:\n\n\n\n---\n" +
        technicalInfo(version, device, language)

    fun mailto(email: String, version: String, device: String, language: String): String =
        "mailto:$email" +
        "?subject=" + "Calle Completa v$version: reporte".encodeURLParameter() +
        "&body=" + body(version, device, language).encodeURLParameter()

    fun githubIssue(reportsUrl: String, version: String, device: String, language: String): String =
        "$reportsUrl/issues/new?body=" + body(version, device, language).encodeURLParameter()
}
