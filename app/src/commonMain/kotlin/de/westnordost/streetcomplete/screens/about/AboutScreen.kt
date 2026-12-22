package de.westnordost.streetcomplete.screens.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.AppBarDefaults
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.tooling.preview.Preview
import de.westnordost.streetcomplete.ApplicationConstants
import de.westnordost.streetcomplete.BuildConfig
import de.westnordost.streetcomplete.resources.*
import de.westnordost.streetcomplete.ui.common.BackIcon
import de.westnordost.streetcomplete.ui.common.NextScreenIcon
import de.westnordost.streetcomplete.ui.common.OpenInBrowserIcon
import de.westnordost.streetcomplete.ui.common.settings.Preference
import de.westnordost.streetcomplete.ui.common.settings.PreferenceCategory
import de.westnordost.streetcomplete.ui.ktx.scrollbar
import de.westnordost.streetcomplete.ui.ktx.tryOpenUri
import de.westnordost.streetcomplete.util.error_reporting.ReportLinks
import de.westnordost.streetcomplete.util.error_reporting.getDeviceSystemInfo
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

@Composable
fun AboutScreen(
    onClickChangelog: () -> Unit,
    onClickCredits: () -> Unit,
    onClickPrivacyStatement: () -> Unit,
    onClickLogs: () -> Unit,
    onClickIntroTutorial: () -> Unit,
    onClickBack: () -> Unit,
    appStoreInfo: AppStoreInfo = koinInject()
) {
    var showDonateDialog by remember { mutableStateOf(false) }

    val uriHandler = LocalUriHandler.current

    val scrollState = rememberScrollState()

    Column(Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text(stringResource(Res.string.action_about2)) },
            windowInsets = AppBarDefaults.topAppBarWindowInsets,
            navigationIcon = { IconButton(onClick = onClickBack) { BackIcon() } },
        )
        Column(modifier = Modifier
            .scrollbar(scrollState)
            .verticalScroll(scrollState)
            .windowInsetsPadding(WindowInsets.safeDrawing.only(
                WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom
            ))
        ) {

            // Calle Completa: logo de AC3
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                co.org.ac3.callecompleta.LogoAc3(Modifier.width(240.dp))
                Text(
                    text = stringResource(Res.string.ac3_based_on_title),
                    style = MaterialTheme.typography.subtitle2,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = stringResource(Res.string.ac3_about_logo_note),
                    style = MaterialTheme.typography.caption,
                    textAlign = TextAlign.Center
                )
            }

            PreferenceCategory(
                stringResource(Res.string.about_title, ApplicationConstants.DISPLAY_NAME),
            ) {

                Preference(
                    name = stringResource(Res.string.about_title_changelog),
                    onClick = { onClickChangelog() },
                ) {
                    Text("v" + BuildConfig.VERSION_NAME)
                    NextScreenIcon()
                }

                Preference(
                    name = stringResource(Res.string.ac3_based_on_title),
                    onClick = { uriHandler.tryOpenUri(ApplicationConstants.ORIGINAL_PROJECT_URL) },
                    description = stringResource(Res.string.ac3_based_on),
                ) { OpenInBrowserIcon() }

                Preference(
                    name = stringResource(Res.string.about_title_authors),
                    onClick = { onClickCredits() },
                ) { NextScreenIcon() }

                Preference(
                    name = stringResource(Res.string.about_title_license),
                    onClick = { uriHandler.tryOpenUri("https://www.gnu.org/licenses/gpl-3.0.html") },
                ) {
                    Text("GPLv3")
                    OpenInBrowserIcon()
                }

                Preference(
                    name = stringResource(Res.string.about_title_privacy_statement),
                    onClick = { onClickPrivacyStatement() },
                ) { NextScreenIcon() }
            }

            PreferenceCategory(stringResource(Res.string.about_category_help)) {
                Preference(
                    name = stringResource(Res.string.about_title_intro),
                    onClick = onClickIntroTutorial,
                )

                Preference(
                    name = stringResource(Res.string.about_title_faq),
                    onClick = { uriHandler.tryOpenUri("https://wiki.openstreetmap.org/wiki/StreetComplete/FAQ") },
                ) { OpenInBrowserIcon() }

                Preference(
                    name = stringResource(Res.string.about_title_report_error),
                    onClick = {
                        uriHandler.tryOpenUri(ReportLinks.mailto(
                            ApplicationConstants.ERROR_REPORTS_EMAIL,
                            BuildConfig.VERSION_NAME,
                            getDeviceSystemInfo(),
                            Locale.current.toLanguageTag(),
                        ))
                    },
                ) { OpenInBrowserIcon() }

                // Calle Completa: los reportes en GitHub son públicos
                Preference(
                    name = stringResource(Res.string.ac3_report_github),
                    onClick = {
                        uriHandler.tryOpenUri(ReportLinks.githubIssue(
                            ApplicationConstants.REPORTS_URL,
                            BuildConfig.VERSION_NAME,
                            getDeviceSystemInfo(),
                            Locale.current.toLanguageTag(),
                        ))
                    },
                ) { OpenInBrowserIcon() }

                Preference(
                    name = stringResource(Res.string.about_title_show_logs),
                    onClick = { onClickLogs() },
                    description = stringResource(Res.string.about_summary_logs),
                ) { NextScreenIcon() }
            }

            PreferenceCategory(stringResource(Res.string.about_category_contribute)) {

                // Calle Completa: campaña de AC3 para las mapatones
                Preference(
                    name = stringResource(Res.string.ac3_support_title),
                    onClick = { uriHandler.tryOpenUri(ApplicationConstants.AC3_SUPPORT_URL) },
                    description = stringResource(Res.string.ac3_support_summary),
                ) { OpenInBrowserIcon() }

                // Calle Completa: make clear that this donation goes to the original app
                Preference(
                    name = stringResource(Res.string.ac3_donate_streetcomplete_title),
                    onClick = { showDonateDialog = true },
                    description = stringResource(Res.string.ac3_donate_streetcomplete_summary),
                )

                Preference(
                    name = stringResource(Res.string.about_title_repository),
                    onClick = { uriHandler.tryOpenUri(ApplicationConstants.PROJECT_URL) },
                ) { OpenInBrowserIcon() }
            }

            PreferenceCategory(stringResource(Res.string.about_category_feedback)) {

                val ratingUri = appStoreInfo.getRatingUri()
                if (ratingUri != null) {
                    Preference(
                        name = stringResource(Res.string.about_title_rate),
                        onClick = { uriHandler.tryOpenUri(ratingUri) },
                    ) { OpenInBrowserIcon() }
                }

                Preference(
                    name = stringResource(Res.string.about_title_feedback),
                    onClick = { uriHandler.tryOpenUri("mailto:" + ApplicationConstants.ERROR_REPORTS_EMAIL) },
                ) { OpenInBrowserIcon() }
            }
        }
    }

    if (showDonateDialog) {
        if (appStoreInfo.disallowsInAppDonationLinks()) {
            AltDonationsDialog { showDonateDialog = false }
        } else {
            DonationsDialog(
                onDismissRequest = { showDonateDialog = false },
                onClickLink = { uriHandler.tryOpenUri(it) }
            )
        }
    }
}

@Preview
@Composable
private fun AboutScreenPreview() {
    AboutScreen({}, {}, {}, {}, {}, {})
}
