package com.self.mysteps.ui.screens.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.self.mysteps.R
import com.self.mysteps.domain.model.dummyDailyStepGoals
import com.self.mysteps.ui.screens.Layout_Toolbar
import com.self.mysteps.ui.screens.home.DailyStepGoalList
import rememberCalendarState

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarScreen() {

    val calendarState = rememberCalendarState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFCFEAE4),
                        Color(0xFFEEF9F6),
                        Color(0xFFFFF8F2)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Layout_Toolbar(
                startIcon = R.drawable.ic_back,
                title = "Calendar",
                endIcon = null
            )

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 28.dp, start = 8.dp, end = 8.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                )
                {
                    CalendarHeader(
                        monthYear = calendarState.monthYear,
                        onPrev = {
                            calendarState.previousMonth()
                        },
                        onNext = {
                            calendarState.nextMonth()
                        }
                    )

                    Spacer(Modifier.height(12.dp))

                    WeekDaysRow()

                    Spacer(Modifier.height(8.dp))

                    CalendarGrid(
                        days = calendarState.days,
                        selectedDate = calendarState.selectedDate,
                        onDateClick = { calendarState.selectDate(it) }
                    )
                }

            }

            Spacer(modifier = Modifier.height(10.dp))


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
            {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 28.dp, start = 8.dp, end = 8.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                )
                {
                    DailyStepsSummaryCard(

                        date = "Tues, Feb 02",
                        stepStatus = "8975 / 10000"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    DailyStepGoalList(items = dummyDailyStepGoals)
                }
            }
        }

    }

}
