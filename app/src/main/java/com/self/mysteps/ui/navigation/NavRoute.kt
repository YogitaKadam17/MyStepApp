package com.self.mysteps.ui.navigation

sealed class NavRoute(val route : String) {
    object Home : NavRoute("home")
    object Calendar : NavRoute("calendar")
    object Stats : NavRoute("stats")
}