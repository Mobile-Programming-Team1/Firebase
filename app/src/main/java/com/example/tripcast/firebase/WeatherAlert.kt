package com.example.tripcast.firebase

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.widget.Toast
import androidx.core.app.NotificationCompat
import com.example.tripcast.R

object WeatherAlert {

    fun showAlertIfWeatherDiffers(
        context: Context,
        expected: String,
        actual: String,
        date: String
    ) {
        if (expected != actual) {
            // 간단한 Toast
            Toast.makeText(
                context,
                "$date\n예보: $expected → 실제: $actual",
                Toast.LENGTH_LONG
            ).show()

            // 시스템 푸시 알림 (선택)
            val channelId = "weather_diff"
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    channelId,
                    "날씨 알림",
                    NotificationManager.IMPORTANCE_DEFAULT
                )
                notificationManager.createNotificationChannel(channel)
            }

            val notification = NotificationCompat.Builder(context, channelId)
                .setSmallIcon(R.drawable.ic_cloudy) // 알림 아이콘 필요
                .setContentTitle("날씨가 달라요!")
                .setContentText("예보: $expected → 실제: $actual")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .build()

            notificationManager.notify(1001, notification)
        }
    }
}