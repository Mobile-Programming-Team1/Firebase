package com.example.tripcast.firebase

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import java.time.LocalDate

object FirebaseTripSaver {
    fun saveTripPlan(selectedDate: LocalDate) {
        val db = Firebase.firestore

        val tripPlan = hashMapOf(
            "uid" to "user123",
            "destination" to "Jeju",
            "startDate" to selectedDate.toString(), //날짜만 받아옴
            "endDate" to selectedDate.toString(),
            "weatherForecast" to "Rain",
            "note" to "해녀 박물관 방문"
        )

        db.collection("plans")
            .add(tripPlan)
            .addOnSuccessListener { documentReference ->
                Log.d("Firestore", "Trip plan saved with ID: ${documentReference.id}")
            }
            .addOnFailureListener { e ->
                Log.w("Firestore", "Error saving trip plan", e)
            }
    }
}

fun fetchPlansForUser(
    context: Context,
    uid: String,
    onComplete: (List<Map<String, Any>>) -> Unit
) {
    val db = Firebase.firestore

    db.collection("plans")
        .whereEqualTo("uid", uid)
        .get()
        .addOnSuccessListener { documents ->
            val plans = documents.mapNotNull { it.data }
            onComplete(plans)
        }
        .addOnFailureListener { e ->
            Toast.makeText(context, "일정 불러오기 실패: ${e.message}", Toast.LENGTH_SHORT).show()
            onComplete(emptyList())
        }
}