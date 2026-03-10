package com.self.mysteps.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StepDao {
    @Query("SELECT * FROM daily_steps WHERE date = :date")
    suspend fun getStepsForDate(date: String): DailyStepEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSteps(entity: DailyStepEntity)

    @Query("SELECT * FROM daily_steps ORDER BY date DESC")
    fun observeAllSteps(): Flow<List<DailyStepEntity>>
}