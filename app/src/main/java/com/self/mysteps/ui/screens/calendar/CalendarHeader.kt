package com.self.mysteps.ui.screens.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.self.mysteps.R
import java.time.LocalDate

@Composable
fun CalendarHeader(
    monthYear: String,
    onPrev: () -> Unit,
    onNext: () -> Unit,
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp),
        horizontalArrangement = Arrangement.Absolute.SpaceEvenly
    ) {

        IconButton(onClick = onPrev) {
            Icon(
                Icons.Default.KeyboardArrowLeft,
                contentDescription = "Previous",
                Modifier.size(30.dp)
            )
        }

        Text(
            text = monthYear,
            fontSize = 18.sp,
            modifier = Modifier.padding(top = 10.dp),
            fontFamily = FontFamily(Font(R.font.font_inter_medium)),
        )

        IconButton(onClick = onNext) {
            Icon(
                Icons.Default.KeyboardArrowRight,
                contentDescription = "Previous",
                Modifier.size(30.dp)
            )

        }

    }

}


@Composable
fun WeekDaysRow() {
    val daysOfWeek = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        daysOfWeek.forEach {
            Text(
                text = it,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                fontFamily = FontFamily(Font(R.font.font_inter_regular)),
                fontSize = 18.sp,
                color = Color.Gray

            )
        }
    }

}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarGrid(
    days: List<CalendarDay>,
    selectedDate: LocalDate?,
    onDateClick: (LocalDate) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(7),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(days) { day ->
            CalendarDayItem(
                day = day,
                isSelected = day.date == selectedDate,
                onClick = { onDateClick(day.date) }
            )

        }
    }

}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarDayItem(
    day: CalendarDay,
    isSelected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .border(
                width = if (isSelected) 1.dp else 0.dp,
                color = if (isSelected) Color(0xFF4DB6AC) else Color.Transparent,
                shape = RoundedCornerShape(6.dp)
            )
            .clickable(enabled = day.isCurrentMonth, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = day.date.dayOfMonth.toString(),
            color = if (day.isCurrentMonth) Color.Black else Color.Gray,
            fontSize = 18.sp
        )
    }


}


data class CalendarDay(
    val date: LocalDate,
    val isCurrentMonth: Boolean
)