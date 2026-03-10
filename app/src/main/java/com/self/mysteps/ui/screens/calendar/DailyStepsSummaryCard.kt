package com.self.mysteps.ui.screens.calendar

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp


@Composable
fun DailyStepsSummaryCard(
    date: String,
    stepStatus : String
) {
   Column(
       modifier = Modifier.fillMaxWidth()
           .padding(16.dp)
   ) {

       Text(
           text = date
       )

       Spacer(modifier = Modifier.height(4.dp))

       Text(
           text = stepStatus
       )
       Spacer(modifier = Modifier.height(4.dp))

       DailyStepsProgressBar(
                progressPercent = 0.57f
            )

       Spacer(modifier = Modifier.height(3.dp))

       Text(
           text ="Today's Goal Reached! "
       )




        }

}


@Composable
fun DailyStepsProgressBar(
    progressPercent: Float,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progressPercent.coerceIn(0f, 1f),
        animationSpec = tween(
            durationMillis = 900,
            easing = FastOutSlowInEasing
        ),
        label = "StepsProgressAnimation"
    )

    LinearProgressIndicator(
        progress = animatedProgress,
        modifier = modifier
            .fillMaxWidth()
            .height(16.dp),
        color = Color(0xFF4DB6AC),
        trackColor = Color(0xFFE0F2EE),
        strokeCap = StrokeCap.Round,   // ✅ THIS fixes the broken edge
    )
}


