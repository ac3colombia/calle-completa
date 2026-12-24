package co.org.ac3.callecompleta

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

private var hasAskedSinceAppStart = false

@Composable
actual fun AskNotificationPermissionEffect(shouldAsk: Boolean) {
    // before Android 13, notifications need no permission
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return

    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}

    LaunchedEffect(shouldAsk) {
        if (!shouldAsk || hasAskedSinceAppStart) return@LaunchedEffect
        val permission = Manifest.permission.POST_NOTIFICATIONS
        val isGranted = ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
        if (!isGranted) {
            hasAskedSinceAppStart = true
            launcher.launch(permission)
        }
    }
}
