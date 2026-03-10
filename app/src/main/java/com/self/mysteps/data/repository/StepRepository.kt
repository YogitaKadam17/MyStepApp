package com.self.mysteps.data.repository

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.self.mysteps.data.local.DailyStepEntity
import com.self.mysteps.data.local.StepDao
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class StepRepository(
    private val stepDao: StepDao
) {
    companion object {
        private const val TAG = "StepRepository"
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun onNewSensorValue(totalStepsFromBoot: Int) {
        val today = LocalDate.now().toString()
        Log.d(TAG, "onNewSensorValue: totalStepsFromBoot=$totalStepsFromBoot, date=$today")

        val todayEntry = stepDao.getStepsForDate(today)

        if (todayEntry == null) {
            // First reading of the day - set baseline
            Log.d(TAG, "First reading today. Setting baseline=$totalStepsFromBoot")
            stepDao.insertSteps(
                DailyStepEntity(
                    date = today,
                    baseline = totalStepsFromBoot,
                    steps = 0,
                    lastUpdated = System.currentTimeMillis()
                )
            )
        } else {
            // Calculate steps since baseline
            val dailySteps = totalStepsFromBoot - todayEntry.baseline
            Log.d(TAG, "Updating steps: baseline=${todayEntry.baseline}, dailySteps=$dailySteps")

            stepDao.insertSteps(
                todayEntry.copy(
                    steps = dailySteps.coerceAtLeast(0),
                    lastUpdated = System.currentTimeMillis()
                )
            )
        }
    }

    fun observeAllSteps(): Flow<List<DailyStepEntity>> {
        return stepDao.observeAllSteps()
    }
}