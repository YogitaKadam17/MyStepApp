package com.self.mysteps.ui.screens.stats

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun StatsProgressBarChart(
    longestStreak: Int,
    data: List<DayStreak>
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Longest Streak", fontSize = 16.sp, color = Color.Gray)
            Text("$longestStreak days", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Chart drawing area (IMPORTANT)
        BarChart(
            data = data,
            maxValue = 60
        )
    }
}




@Composable
fun BarChart(
    data: List<DayStreak>,
    maxValue: Int
) {
    Column {

        // 🔹 Bars + Y-axis (same height reference)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp), // ✅ fixed chart area
            verticalAlignment = Alignment.Bottom
        ) {

            // Y-axis
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(end = 8.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                listOf(60, 50, 20, 0).forEach {
                    Text(it.toString(), fontSize = 12.sp, color = Color.Gray)
                }
            }

            // Bars
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                data.forEach {
                    Bar(it, maxValue)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 🔹 X-axis labels (separate row → no clipping)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 28.dp), // aligns under bars
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            data.forEach {
                Text(it.day, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun Bar(
    item: DayStreak,
    maxValue: Int
) {
    val ratio = item.value.toFloat() / maxValue

    Box(
        modifier = Modifier
            .width(18.dp)
            .fillMaxHeight(ratio)
            .background(
                color = when {
                    item.isHighlight -> Color(0xFFF6C453)
                    item.value >= 50 -> Color(0xFF9AD7A1)
                    else -> Color(0xFF6FC2B8)
                },
                shape = RoundedCornerShape(6.dp)
            )
    )
}






data class DayStreak(
    val day: String,
    val value: Int,
    val isHighlight: Boolean = false
)

val streakData = listOf(
    DayStreak("Sun", 45),
    DayStreak("Tu", 52),
    DayStreak("Tie", 48),
    DayStreak("Wed", 55, isHighlight = true),
    DayStreak("Tha", 49),
    DayStreak("Fa", 58),
    DayStreak("Sat", 50),
    DayStreak("Sut", 35),
    DayStreak("Sun", 28)
)

