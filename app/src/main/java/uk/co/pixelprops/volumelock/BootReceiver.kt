package uk.co.pixelprops.volumelock
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED || !VolumeSettings.isEnabled(context)) return
        val service = Intent(context, VolumeMonitorService::class.java).setAction(VolumeMonitorService.ACTION_START)
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) context.startForegroundService(service) else context.startService(service)
        } catch (_: RuntimeException) {
            // OEM/Android background-start restrictions can block automatic restart.
            // The user can reopen the app and enable protection again.
        }
    }
}
