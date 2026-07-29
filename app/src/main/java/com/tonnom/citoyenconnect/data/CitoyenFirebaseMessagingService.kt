package com.tonnom.citoyenconnect.data
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.tonnom.citoyenconnect.R

const val CHANNEL_ID = "incident_status_channel"

class CitoyenFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        val title = message.notification?.title ?: "CitoyenConnect"
        val body = message.notification?.body ?: "Mise à jour de votre signalement"
        showNotification(this, title, body)
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // Le token pourra être envoyé à un backend plus tard pour cibler cet appareil
    }
}

fun createNotificationChannel(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Statut des signalements",
            NotificationManager.IMPORTANCE_DEFAULT
        )
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }
}

fun showNotification(context: Context, title: String, body: String) {
    val notification = NotificationCompat.Builder(context, CHANNEL_ID)
        .setContentTitle(title)
        .setContentText(body)
        .setSmallIcon(R.mipmap.ic_launcher)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context).apply {
        notify(System.currentTimeMillis().toInt(), notification)
    }
}