package com.self.mysteps.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_steps")
data class DailyStepEntity (
    @PrimaryKey val date : String,
    val baseline : Int,
    val steps : Int,
    val lastUpdated : Long

)


/*
Explanation
@Entity -> tell Room "this is a table"
tableName = "daily_steps" ->table name
@PrimaryKey val date
only row per day
prevent duplicated
baseline - needed to calculate daily steps
steps - what user sees
lastUpdated - usefull for sync/ debug later

*/
