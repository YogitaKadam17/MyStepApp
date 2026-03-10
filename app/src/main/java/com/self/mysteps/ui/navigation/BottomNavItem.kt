package com.self.mysteps.ui.navigation

import com.self.mysteps.R
import androidx.annotation.DrawableRes

data class BottomNavItem (
    val route : String,
    @DrawableRes val icon : Int,
    val label : String
)


val bottomNavItems = listOf(
    BottomNavItem(
        route = NavRoute.Home.route,
        icon =  R.drawable.ic_home_selected,
        label = "Home"

    ),

    BottomNavItem(
        route = NavRoute.Calendar.route,
        icon = R.drawable.ic_calendar_selected,
        label = "Calendar"
    ),

    BottomNavItem(
        route = NavRoute.Stats.route,
        icon = R.drawable.ic_stats_selected,
        label = "Stats"
    )




)