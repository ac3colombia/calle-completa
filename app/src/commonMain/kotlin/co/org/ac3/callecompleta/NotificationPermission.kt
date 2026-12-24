package co.org.ac3.callecompleta

import androidx.compose.runtime.Composable

/** Asks for the permission to show notifications as soon as [shouldAsk] is true, at most once
 *  each time the app is started. Does nothing where no permission is necessary. */
@Composable
expect fun AskNotificationPermissionEffect(shouldAsk: Boolean)
