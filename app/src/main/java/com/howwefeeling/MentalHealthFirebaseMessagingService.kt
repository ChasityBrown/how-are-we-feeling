package com.howwefeeling

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.howwefeeling.MainActivity
import com.howwefeeling.R

class MentalHealthFirebaseMessagingService : FirebaseMessagingService() {

    companion object {
        private const val TAG = "FCMService"
        private const val CHANNEL_ID = "mental_health_notifications"
        private const val NOTIFICATION_ID = 1001
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    /**
     * Called when a new token for the default Firebase project is generated.
     * This is invoked after app install, app restore, app update, or when data is cleared.
     */
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d(TAG, "Refreshed token: $token")

        // Send token to your server for targeted messaging
        sendTokenToServer(token)

        // Store token locally if needed
        storeTokenLocally(token)
    }

    /**
     * Called when message is received.
     */
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        Log.d(TAG, "From: ${remoteMessage.from}")

        // Check if message contains data payload
        if (remoteMessage.data.isNotEmpty()) {
            Log.d(TAG, "Message data payload: ${remoteMessage.data}")
            handleDataMessage(remoteMessage.data)
        }

        // Check if message contains notification payload
        remoteMessage.notification?.let {
            Log.d(TAG, "Message Notification Body: ${it.body}")
            showNotification(it.title, it.body)
        }
    }

    /**
     * Create notification channel for Android O and above
     */
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Mental Health Notifications"
            val descriptionText = "Notifications for mental health reminders and updates"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }

            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    /**
     * Display notification to user
     */
    private fun showNotification(title: String?, body: String?) {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val pendingIntent: PendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notificationBuilder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification) // You'll need to add this icon
            .setContentTitle(title ?: "How We Feeling")
            .setContentText(body ?: "Check in with your mental health")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(NOTIFICATION_ID, notificationBuilder.build())
    }

    /**
     * Handle data messages - customize based on your app's needs
     */
    private fun handleDataMessage(data: Map<String, String>) {
        val type = data["type"]
        val action = data["action"]

        when (type) {
            "mood_reminder" -> {
                // Handle mood tracking reminder
                Log.d(TAG, "Received mood reminder")
                showNotification("Mood Check-in", "How are you feeling today?")
            }
            "motivational" -> {
                // Handle motivational message
                val message = data["message"]
                showNotification("Daily Motivation", message)
            }
            "appointment" -> {
                // Handle appointment reminder
                val appointmentTime = data["time"]
                showNotification("Appointment Reminder", "You have an appointment at $appointmentTime")
            }
            else -> {
                // Handle generic message
                showNotification(data["title"], data["body"])
            }
        }
    }

    /**
     * Send token to your server for targeted messaging
     */
    private fun sendTokenToServer(token: String) {
        // TODO: Implement server API call to store token
        // Example:
        // ApiService.updateFCMToken(token)
        Log.d(TAG, "Sending token to server: $token")
    }

    /**
     * Store token locally in SharedPreferences
     */
    private fun storeTokenLocally(token: String) {
        val sharedPreferences = getSharedPreferences("FCMToken", Context.MODE_PRIVATE)
        with(sharedPreferences.edit()) {
            putString("fcm_token", token)
            apply()
        }
        Log.d(TAG, "Token stored locally: $token")
    }
}