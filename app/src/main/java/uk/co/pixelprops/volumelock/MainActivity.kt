package uk.co.pixelprops.volumelock
import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.media.AudioManager
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.Switch
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var audio: AudioManager
    private lateinit var targetLabel: TextView
    private lateinit var statusLabel: TextView
    private lateinit var protectionSwitch: Switch
    private lateinit var seekBar: SeekBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        audio = getSystemService(AUDIO_SERVICE) as AudioManager
        requestNotificationPermissionIfNeeded()
        buildScreen()
        refreshStatus()
    }
    override fun onResume() { super.onResume(); if (::statusLabel.isInitialized) refreshStatus() }

    private fun buildScreen() {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(28, 36, 28, 24); gravity = Gravity.TOP }
        root.addView(TextView(this).apply { text = "Volume Lock"; textSize = 30f; setTextColor(0xFF172033.toInt()) }, matchWrap())
        root.addView(TextView(this).apply { text = "Keep your ringtone above your chosen level."; textSize = 16f; setPadding(0, 8, 0, 28) }, matchWrap())
        targetLabel = TextView(this).apply { textSize = 22f }
        root.addView(targetLabel, matchWrap())
        seekBar = SeekBar(this).apply {
            max = 100
            progress = VolumeSettings.targetPercent(this@MainActivity)
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, value: Int, fromUser: Boolean) {
                    targetLabel.text = "Minimum ringtone volume: " + value + "%"
                    if (fromUser) { VolumeSettings.setTargetPercent(this@MainActivity, value); sendServiceUpdate() }
                }
                override fun onStartTrackingTouch(bar: SeekBar?) = Unit
                override fun onStopTrackingTouch(bar: SeekBar?) = Unit
            })
        }
        root.addView(seekBar, matchWrap())
        protectionSwitch = Switch(this).apply {
            text = "Protect ringtone volume"; textSize = 18f; isChecked = VolumeSettings.isEnabled(this@MainActivity); setPadding(0, 28, 0, 18)
            setOnCheckedChangeListener { _, enabled -> setProtection(enabled) }
        }
        root.addView(protectionSwitch, matchWrap())
        statusLabel = TextView(this).apply { textSize = 15f; setPadding(0, 16, 0, 24) }
        root.addView(statusLabel, matchWrap())
        root.addView(Button(this).apply {
            text = "Set current ringtone volume as target"
            setOnClickListener {
                val max = audio.getStreamMaxVolume(AudioManager.STREAM_RING).coerceAtLeast(1)
                val current = audio.getStreamVolume(AudioManager.STREAM_RING)
                val percent = (current * 100f / max).toInt()
                seekBar.progress = percent
                VolumeSettings.setTargetPercent(this@MainActivity, percent)
                refreshStatus()
            }
        }, matchWrap())
        root.addView(TextView(this).apply {
            text = "Important: this protects ringtone volume only. It does not turn off Silent, Vibrate or Do Not Disturb mode. Android or Blackview battery controls may stop background monitoring."
            textSize = 13f; setPadding(0, 28, 0, 0)
        }, matchWrap())
        setContentView(root)
        targetLabel.text = "Minimum ringtone volume: " + seekBar.progress + "%"
    }
    private fun setProtection(enabled: Boolean) {
        VolumeSettings.setEnabled(this, enabled)
        val intent = Intent(this, VolumeMonitorService::class.java).setAction(if (enabled) VolumeMonitorService.ACTION_START else VolumeMonitorService.ACTION_STOP)
        try {
            if (enabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) startForegroundService(intent) else startService(intent)
            refreshStatus()
        } catch (_: RuntimeException) {
            VolumeSettings.setEnabled(this, false)
            protectionSwitch.isChecked = false
            statusLabel.text = "Could not start protection. Check notification and battery permissions, then try again."
        }
    }
    private fun sendServiceUpdate() {
        if (VolumeSettings.isEnabled(this)) {
            val intent = Intent(this, VolumeMonitorService::class.java).setAction(VolumeMonitorService.ACTION_START)
            try { if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) startForegroundService(intent) else startService(intent) }
            catch (_: RuntimeException) { statusLabel.text = "Protection may have stopped. Please restart it." }
        }
    }
    private fun refreshStatus() {
        val mode = when (audio.ringerMode) {
            AudioManager.RINGER_MODE_SILENT -> "Silent mode is selected"
            AudioManager.RINGER_MODE_VIBRATE -> "Vibrate mode is selected"
            else -> "Ring mode is selected"
        }
        statusLabel.text = if (VolumeSettings.isEnabled(this))
            "Protection enabled. " + mode + ". Keep this app's background activity unrestricted in Blackview settings."
        else "Protection is off. " + mode + "."
    }
    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 4102)
    }
    private fun matchWrap() = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
}
