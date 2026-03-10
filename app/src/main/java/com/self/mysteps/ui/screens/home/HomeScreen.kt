package com.self.mysteps.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.self.mysteps.R
import com.self.mysteps.data.sensor.StepSensorDataSource
import com.self.mysteps.domain.model.dummyDailyStepGoals
import com.self.mysteps.ui.screens.Layout_Toolbar
import com.self.mysteps.ui.screens.home.viewmodel.HomeViewModel


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    isPermissionGranted: Boolean = false,
    isBackgroundTrackingEnabled: Boolean = false,
    onToggleBackgroundTracking: (Boolean) -> Unit = {}
) {

    val context = LocalContext.current
    val steps by viewModel.todaySteps.collectAsState()
    val goalSteps = 10000
    val stepsLeft = (goalSteps - steps).coerceAtLeast(0)
    val percentage = (steps.toFloat() / goalSteps).coerceIn(0f, 1f)

    // Only create sensor when permission is granted AND background tracking is disabled
    // (If background service is running, it handles sensor updates)
    val stepSensor = remember(isPermissionGranted, isBackgroundTrackingEnabled) {
        if (isPermissionGranted && !isBackgroundTrackingEnabled) {
            StepSensorDataSource(context) { totalSteps ->
                viewModel.onSensorUpdate(totalSteps)
            }
        } else {
            null
        }
    }

    // Start/stop sensor based on permission (only when not using background service)
    DisposableEffect(isPermissionGranted, isBackgroundTrackingEnabled) {
        if (isPermissionGranted && !isBackgroundTrackingEnabled && stepSensor != null) {
            stepSensor.start()
        }

        onDispose {
            stepSensor?.stop()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFCFEAE4), Color(0xFFEEF9F6), Color(0xFFFFF8F2)
                    )
                )
            )
    ) {

        Column(modifier = Modifier.fillMaxSize()) {

            Layout_Toolbar(
                startIcon = R.drawable.ic_next, title = "Home", endIcon = R.drawable.ic_settings
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Text(
                    text = "Today's Goal",
                    fontFamily = FontFamily(Font(R.font.font_inter_bold)),
                    fontSize = 22.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "10,000 Steps",
                    fontFamily = FontFamily(Font(R.font.font_inter_medium)),
                    fontSize = 26.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))
            }

            Box(
                modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center
            ) {

                StepsProgressCard(
                    percentage = percentage, steps = steps, radius = 120.dp, strokeWidth = 20.dp
                )

            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (stepsLeft > 0) {
                        "$stepsLeft steps left to reach today's goal!"
                    } else {
                        "Congratulations! Goal reached!"
                    },
                    fontFamily = FontFamily(Font(R.font.font_inter_light)),
                    fontSize = 16.sp,
                )
            }

            // Background Tracking Toggle
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Background Tracking",
                            fontFamily = FontFamily(Font(R.font.font_inter_medium)),
                            fontSize = 16.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = if (isBackgroundTrackingEnabled) "Tracking even when app is closed" else "Only tracks when app is open",
                            fontFamily = FontFamily(Font(R.font.font_inter_light)),
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                    Switch(
                        checked = isBackgroundTrackingEnabled,
                        onCheckedChange = onToggleBackgroundTracking,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = Color(0xFF4DB6AC),
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = Color.LightGray
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 28.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    DailyStepGoalList(
                        items = dummyDailyStepGoals
                    )
                }
            }

        }
    }

}





