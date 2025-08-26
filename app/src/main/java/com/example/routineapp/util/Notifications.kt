package com.example.routineapp.util

import android.app.*
import android.content.*
import android.os.Build
import androidx.core.app.NotificationCompat
import java.time.LocalTime

private const val CHANNEL_ID = "routine_channel"

fun scheduleReminder(ctx: Context, title: String, time: String) {
    if (Build.VERSION.SDK_INT >= 26) {
        val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (nm.getNotificationChannel(CHANNEL_ID) == null) {
            nm.createNotificationChannel(
                NotificationChannel(CHANNEL_ID, "Routine", NotificationManager.IMPORTANCE_DEFAULT)
            )
        }
    }
    val parsed = try { LocalTime.parse(time) } catch (t: Throwable) { null }
    val h = parsed?.hour ?: 9
    val m = parsed?.minute ?: 0
    val trigger = java.util.Calendar.getInstance().apply {
        timeInMillis = System.currentTimeMillis()
        set(java.util.Calendar.HOUR_OF_DAY, h)
        set(java.util.Calendar.MINUTE, m)
        set(java.util.Calendar.SECOND, 0)
    }.timeInMillis

    val intent = Intent(ctx, NotificationReceiver::class.java).apply {
        putExtra("title", title)
    }
    val pi = PendingIntent.getBroadcast(ctx, title.hashCode(), intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    val am = ctx.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, trigger, pi)
}

class NotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val title = intent.getStringExtra("title") ?: "Rutina"
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Recordatorio")
            .setContentText(title)
            .setAutoCancel(true)
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.notify(title.hashCode(), builder.build())
    }
}

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // Reprogramar alarmas si guardas tus eventos (opcional).
    }
}
