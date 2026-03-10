package com.self.mysteps.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.self.mysteps.R
import com.self.mysteps.domain.model.DailyStepGoal


@Composable
fun DailyStepGoalItem(
    item: DailyStepGoal
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Date
        Text(
            text = item.userDate,
            modifier = Modifier.weight(1.2f),
            fontSize = 14.sp,
            color = colorResource(R.color.daily_steps_text_color)
        )

        // Goal
        Text(
            text = item.userGoalSteps.toString(),
            modifier = Modifier.weight(1f),
            fontSize = 14.sp,
            color = colorResource(R.color.daily_steps_text_color)
        )

        // Achieved
        Text(
            text = item.userAchievedSteps.toString(),
            modifier = Modifier.weight(1f),
            fontSize = 14.sp,
            color = colorResource(R.color.daily_steps_text_color)
        )


        Image(
            painter = painterResource(
                if (item.isUserGoalAchieved)
                    R.drawable.ic_correct
                else
                    R.drawable.ic_wrong
            ),
            contentDescription = null,
            modifier = Modifier
                .size(38.dp)
                .padding(start = 8.dp)
        )
    }
}