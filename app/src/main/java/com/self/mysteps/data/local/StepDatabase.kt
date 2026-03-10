package com.self.mysteps.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [DailyStepEntity::class],
    version = 1,
    exportSchema = false
)

abstract class StepDatabase : RoomDatabase() {
    abstract fun stepDao() : StepDao
}