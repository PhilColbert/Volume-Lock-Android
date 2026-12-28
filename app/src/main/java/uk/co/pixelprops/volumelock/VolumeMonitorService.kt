package uk.co.pixelprops.volumelock
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.media.AudioManager
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper

class VolumeMonitorService : Service() {
    private lateinit var audio: AudioManager
    private val handler = Handler(Looper.getMainLooper())
    private val monitor = object : Runnable {
        override fun run() {
            if (!VolumeSettings.isEnabled(this@VolumeMonitorService)) { stopProtection(); return }
            correctRingtoneIfNeeded()
            handler.postDelayed(this, CHECK_INTERVAL_MS)
        }
    }
    override fun onCreate() {
        super.onCreate()
        audio = getSystemService(AUDIO_SERVICE) as AudioManager
        createNotificationChannel()
    }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_STOP -> { VolumeSettings.setEnabled(this, false); stopProtection(); return START_NOT_STICKY }
            ACTION_START, null -> {
                if (!VolumeSettings.isEnabled(this)) { stopSelf(); return START_NOT_STICKY }
                startForeground(NOTIFICATION_ID, buildNotification("Ringtone protection is running"))
                handler.removeCallbacks(monitor)
                handler.post(monitor)
            }
        }
        return START_STICKY
    }
    private fun correctRingtoneIfNeeded() {
        // Deliberately do not change ringer mode or Do Not Disturb.
        if (audio.ringerMode != AudioManager.RINGER_MODE_NORMAL) {
            updateNotification("Silent/vibrate mode is selected; switch to Ring to hear calls")
            return
        }
        val max = audio.getStreamMaxVolume(AudioManager.STREAM_RING)
        if (max <= 0) return
        val percent = VolumeSettings.targetPercent(this)
        val target = ((percent / 100.0) * max).toInt().coerceIn(0, max)
        val current = audio.getStreamVolume(AudioManager.STREAM_RING)
        if (current < target) {
            audio.setStreamVolume(AudioManager.STREAM_RING, target, 0)
            updateNotification("Ringtone volume restored to " + percent + "%")
        } else updateNotification("Ringtone protection is running")
    }
    private fun updateNotification(message: String) {
        (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).notify(NOTIFICATION_ID, buildNotification(message))
    }
    private fun buildNotification(message: String): Notification {
        val openApp = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val stop = PendingIntent.getService(this, 1, Intent(this, VolumeMonitorService::class.java).setAction(ACTION_STOP), PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) Notification.Builder(this, CHANNEL_ID) else {
            @Suppress("DEPRECATION") Notification.Builder(this)
        }
        return builder.setSmallIcon(android.R.drawable.ic_lock_silent_mode_off)
            .setContentTitle("Volume Lock").setContentText(message).setContentIntent(openApp)
            .setOngoing(true).addAction(android.R.drawable.ic_media_pause, "Turn off", stop).build()
    }
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(CHANNEL_ID, "Ringtone protection", NotificationManager.IMPORTANCE_LOW)
            channel.description = "Shows when ringtone volume protection is active."
            (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).createNotificationChannel(channel)
        }
    }
    private fun stopProtection() {
        handler.removeCallbacks(monitor)
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }
    override fun onDestroy() { handler.removeCallbacks(monitor); super.onDestroy() }
    override fun onBind(intent: Intent?): IBinder? = null
    companion object {
        const val ACTION_START = "uk.co.pixelprops.volumelock.START"
        const val ACTION_STOP = "uk.co.pixelprops.volumelock.STOP"
        private const val CHANNEL_ID = "ringtone_protection"
        private const val NOTIFICATION_ID = 4101
        private const val CHECK_INTERVAL_MS = 2000L
    }
}
