package com.example.tripcast.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tripcast.ui.components.CalendarView
import com.example.tripcast.firebase.FirebaseTripSaver
import java.time.LocalDate

@Composable
fun CalendarScreen(
    modifier: Modifier = Modifier,
    onNavigateToSearch: () -> Unit
) {
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            CalendarView(
                onDateSelected = { date ->
                    selectedDate = date
                }
            )
        }

        item {
            FilledTonalButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    selectedDate?.let {
                        FirebaseTripSaver.saveTripPlan(it)
                    }
                }
            ) {
                Text("일정 추가하기")
            }
        }
    }
}