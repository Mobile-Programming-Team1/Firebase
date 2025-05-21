package com.example.tripcast.firebase

import android.content.Context
import android.widget.Toast
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

object FirebaseTripFetcher {

    fun checkWeatherAndNotify(context: Context, uid: String) {
        val db = Firebase.firestore

        db.collection("plans")
            .whereEqualTo("uid", uid)
            .get()
            .addOnSuccessListener { result ->
                for (document in result) {
                    val data = document.data
                    val expected = data["weatherForecast"]?.toString() ?: continue
                    val actual = listOf("맑음", "흐림", "비", "눈").random()
                    val date = data["startDate"]?.toString() ?: "날짜 없음"

                    WeatherAlert.showAlertIfWeatherDiffers(
                        context = context,
                        expected = expected,
                        actual = actual,
                        date = date
                    )
                }
            }
            .addOnFailureListener {
                Toast.makeText(context, "일정 불러오기 실패", Toast.LENGTH_SHORT).show()
            }
    }
}