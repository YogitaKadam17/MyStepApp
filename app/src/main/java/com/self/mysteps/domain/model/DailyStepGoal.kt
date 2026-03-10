package com.self.mysteps.domain.model

data class DailyStepGoal(
    val userDate : String,
    val userGoalSteps : Int,
    val userAchievedSteps : Int,
)
{
    val isUserGoalAchieved : Boolean
        get() = userAchievedSteps >= userGoalSteps

}


val dummyDailyStepGoals = listOf(
    DailyStepGoal("1 Feb", 10000, 7809),
    DailyStepGoal("31 Jan", 9000, 9200),
    DailyStepGoal("30 Jan", 10000, 10000),
    DailyStepGoal("29 Jan", 8000, 6400),
    DailyStepGoal("29 Jan", 8000, 6400),
    DailyStepGoal("29 Jan", 8000, 6400),
    DailyStepGoal("29 Jan", 8000, 6400),
    DailyStepGoal("29 Jan", 8000, 6400),
    DailyStepGoal("29 Jan", 8000, 6400),
    DailyStepGoal("29 Jan", 8000, 6400),
    DailyStepGoal("29 Jan", 8000, 6400),
)
