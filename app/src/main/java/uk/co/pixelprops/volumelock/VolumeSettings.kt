package uk.co.pixelprops.volumelock
import android.content.Context
object VolumeSettings {
    private const val PREFS = "volume_lock_settings"
    private const val KEY_TARGET = "ring_target_percent"
    private const val KEY_ENABLED = "protection_enabled"
    fun targetPercent(context: Context): Int = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY_TARGET, 80).coerceIn(0, 100)
    fun setTargetPercent(context: Context, value: Int) { context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putInt(KEY_TARGET, value.coerceIn(0, 100)).apply() }
    fun isEnabled(context: Context): Boolean = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(KEY_ENABLED, false)
    fun setEnabled(context: Context, enabled: Boolean) { context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(KEY_ENABLED, enabled).apply() }
}
