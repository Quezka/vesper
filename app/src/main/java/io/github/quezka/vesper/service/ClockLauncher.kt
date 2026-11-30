package io.github.quezka.vesper.service

import android.app.KeyguardManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.PowerManager
import android.provider.Settings
import io.github.quezka.vesper.R
import io.github.quezka.vesper.ui.ClockActivity

/**
 * Brings the clock up when the charger is plugged in. With "display over other apps" the activity starts directly;
 * without it a full-screen notification does the job (the system shows it over the lock screen).
 */
object ClockLauncher {
    const val CHANNEL_WAIT = "wait"
    const val CHANNEL_CHARGING = "charging"
    private const val ID_CHARGING = 2

    fun createChannels(context: Context) {
        val nm = context.getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_WAIT, context.getString(R.string.channel_wait), NotificationManager.IMPORTANCE_MIN)
        )
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_CHARGING, context.getString(R.string.channel_charging), NotificationManager.IMPORTANCE_HIGH)
                .apply { setSound(null, null); enableVibration(false) }
        )
    }

    /** Whether a charger or a USB cable is connected right now. */
    fun isPluggedIn(context: Context): Boolean {
        val status = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        return (status?.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0) ?: 0) != 0
    }

    fun open(context: Context) {
        val intent = Intent(context, ClockActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val locked = context.getSystemService(KeyguardManager::class.java).isKeyguardLocked ||
            !context.getSystemService(PowerManager::class.java).isInteractive
        if (locked) wake(context) // screen off: start alone stays dark | gets dropped
        if (Settings.canDrawOverlays(context)) {
            try {
                context.startActivity(intent)
            } catch (_: Exception) {
            }
            if (!locked) return
            // locked: miui may drop the background start -> full-screen notification as well (system opens it)
        }
        val pi = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val n = Notification.Builder(context, CHANNEL_CHARGING)
            .setSmallIcon(R.drawable.ic_stat)
            .setContentTitle(context.getString(R.string.charging_title))
            .setContentText(context.getString(R.string.charging_text))
            .setCategory(Notification.CATEGORY_ALARM)
            .setContentIntent(pi)
            .setFullScreenIntent(pi, true)
            .setAutoCancel(true)
            .build()
        context.getSystemService(NotificationManager::class.java).notify(ID_CHARGING, n)
    }

    @Suppress("DEPRECATION") // only way for a service to light the screen; released after 5 s
    private fun wake(context: Context) {
        val pm = context.getSystemService(PowerManager::class.java)
        pm.newWakeLock(PowerManager.SCREEN_BRIGHT_WAKE_LOCK or PowerManager.ACQUIRE_CAUSES_WAKEUP, "vesper:charge")
            .acquire(5_000)
    }

    fun dismissPrompt(context: Context) = context.getSystemService(NotificationManager::class.java).cancel(ID_CHARGING)
}
