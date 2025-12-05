package com.example.cluade.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.cluade.MainActivity
import com.example.cluade.R

class MotivationalNotificationWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            createNotificationChannel()
            showMotivationalNotification()
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Mensajes Motivacionales"
            val descriptionText = "Notificaciones inspiradoras y motivacionales"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }

            val notificationManager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun showMotivationalNotification() {
        val intent = Intent(applicationContext, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val pendingIntent = PendingIntent.getActivity(
            applicationContext,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE
        )

        val mensajesMotivacionales = listOf(
            "🌟 Cada día es una nueva oportunidad para sentirte mejor",
            "💪 Eres más fuerte de lo que piensas",
            "🌈 Después de la tormenta, siempre viene la calma",
            "✨ Tu bienestar mental es tan importante como tu salud física",
            "🦋 Pequeños pasos también son progreso",
            "🌸 Está bien no estar bien todo el tiempo",
            "🌻 Eres suficiente tal como eres",
            "💚 Cuidarte a ti mismo no es egoísmo, es necesario",
            "🎯 Concéntrate en el progreso, no en la perfección",
            "🌙 Descansa cuando lo necesites, no te rindas",
            "☀️ Cada mañana trae nuevas posibilidades",
            "🎨 Tu salud mental merece la misma atención que tu cuerpo",
            "🌺 Celebra tus pequeñas victorias",
            "🦄 Eres más valiente de lo que crees",
            "🌊 Respira profundo, puedes con esto",
            "🎵 La alegría también se encuentra en los momentos pequeños",
            "🍃 El autocuidado es productividad",
            "🌠 Tus sentimientos son válidos",
            "💫 Hoy puede ser un buen día",
            "🦚 Mereces paz y tranquilidad",
            "🌟 No estás solo en esto",
            "💎 Eres una prioridad en tu propia vida",
            "🏔️ Los días difíciles también pasan",
            "🦋 Transformación requiere tiempo",
            "🌱 Estás creciendo, aunque no lo veas"
        )

        val mensaje = mensajesMotivacionales.random()

        val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("SonrieCampeche 💚")
            .setContentText(mensaje)
            .setStyle(NotificationCompat.BigTextStyle().bigText(mensaje))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(applicationContext).notify(
            System.currentTimeMillis().toInt(),
            notification
        )
    }

    companion object {
        const val CHANNEL_ID = "motivational_channel"
        const val WORK_NAME = "motivational_notification_work"
    }
}
