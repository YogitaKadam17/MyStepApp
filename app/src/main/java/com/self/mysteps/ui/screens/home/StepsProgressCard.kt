package com.self.mysteps.ui.screens.home


import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.self.mysteps.R


@Composable
fun StepsProgressCard(
    percentage : Float,
    steps: Int,
    fontSize : TextUnit = 28.sp,
    radius : Dp = 50.dp,
    color : Color = Color.Green,
    strokeWidth : Dp = 8.dp,
    animationDuration : Int = 1000,
    progressColor: Color = Color(0xFF4DB6AC),
    backgroundColor: Color = Color(0xFFFFFFFF),
    ) {

    var animationPlayed by remember { mutableStateOf(false) }

    val animatedProgress by animateFloatAsState(
        targetValue = if (animationPlayed) percentage else 0f,
        animationSpec = tween(durationMillis = animationDuration),
        label = "progress"
    )
    LaunchedEffect(key1 = true) {
        animationPlayed = true
    }

    Box (
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(radius*2f)
    ){
        Canvas(
            modifier = Modifier.size(radius*2f)){
            drawArc(
                color = backgroundColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(
                    width = strokeWidth.toPx(),
                    cap = StrokeCap.Round
                )
            )

            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = 360f *  animatedProgress,
                useCenter = false,
                style = Stroke(
                    width = strokeWidth.toPx(),
                    cap = StrokeCap.Round
                )

            )

            }

        Column (
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                text = steps.toString(),
                fontSize = 30.sp,
                fontFamily = FontFamily(Font(R.font.font_inter_medium)),
                color = Color.DarkGray
            )

            Text(
                text = "Steps",
                fontSize = 20.sp,
                fontFamily = FontFamily(Font(R.font.font_inter_regular)),
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${(percentage * 100).toInt()}%",
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.font_inter_medium)),
                color = progressColor,
                fontWeight = FontWeight.Medium

            )
        }

    }


}


