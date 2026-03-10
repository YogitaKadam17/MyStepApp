package com.self.mysteps

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.self.mysteps.service.StepTrackingService
import com.self.mysteps.ui.components.BottomNavBar
import com.self.mysteps.ui.navigation.NavRoute
import com.self.mysteps.ui.screens.calendar.CalendarScreen
import com.self.mysteps.ui.screens.home.HomeScreen
import com.self.mysteps.ui.screens.home.viewmodel.HomeViewModel
import com.self.mysteps.ui.screens.stats.StatsScreen
import com.self.mysteps.ui.theme.MyStepsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // Track permissions
    private val isActivityPermissionGranted = mutableStateOf(false)
    private val isBackgroundTrackingEnabled = mutableStateOf(false)

    // Activity Recognition permission launcher
    private val activityPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        isActivityPermissionGranted.value = granted
        if (granted) {
            // Request notification permission next (for Android 13+)
            requestNotificationPermission()
        } else {
            Toast.makeText(
                this,
                "Step tracking requires Activity Recognition permission",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // Notification permission launcher (Android 13+)
    private val notificationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            // All permissions granted - start background service
            startBackgroundTracking()
        }
        // Even if notification denied, we can still track (just no notification)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load saved preference
        loadTrackingPreference()

        // Check and request permissions
        checkAndRequestPermissions()

        setContent {
            MyStepsTheme {
                val navController = rememberNavController()

                Scaffold(
                    bottomBar = {
                        BottomNavBar(navController)
                    }
                ) { padding ->
                    NavHost(
                        navController = navController,
                        startDestination = NavRoute.Home.route,
                        modifier = Modifier.padding(padding)
                    ) {
                        composable(NavRoute.Home.route) {
                            val homeViewModel: HomeViewModel = hiltViewModel()
                            HomeScreen(
                                viewModel = homeViewModel,
                                isPermissionGranted = isActivityPermissionGranted.value,
                                isBackgroundTrackingEnabled = isBackgroundTrackingEnabled.value,
                                onToggleBackgroundTracking = { enabled ->
                                    toggleBackgroundTracking(enabled)
                                }
                            )
                        }
                        composable(NavRoute.Calendar.route) { CalendarScreen() }
                        composable(NavRoute.Stats.route) { StatsScreen() }
                    }
                }
            }
        }
    }

    private fun loadTrackingPreference() {
        val prefs = getSharedPreferences("step_prefs", Context.MODE_PRIVATE)
        isBackgroundTrackingEnabled.value = prefs.getBoolean("background_tracking_enabled", false)
    }

    private fun saveTrackingPreference(enabled: Boolean) {
        val prefs = getSharedPreferences("step_prefs", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("background_tracking_enabled", enabled).apply()
    }

    private fun checkAndRequestPermissions() {
        // Check Activity Recognition permission (Android 10+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACTIVITY_RECOGNITION
                ) == PackageManager.PERMISSION_GRANTED -> {
                    isActivityPermissionGranted.value = true
                    // If background tracking was enabled, restart service
                    if (isBackgroundTrackingEnabled.value) {
                        requestNotificationPermission()
                    }
                }
                else -> {
                    activityPermissionLauncher.launch(Manifest.permission.ACTIVITY_RECOGNITION)
                }
            }
        } else {
            // Below Android 10, permission is granted at install time
            isActivityPermissionGranted.value = true
            if (isBackgroundTrackingEnabled.value) {
                startBackgroundTracking()
            }
        }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED -> {
                    startBackgroundTracking()
                }
                else -> {
                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        } else {
            startBackgroundTracking()
        }
    }

    private fun toggleBackgroundTracking(enabled: Boolean) {
        isBackgroundTrackingEnabled.value = enabled
        saveTrackingPreference(enabled)

        if (enabled) {
            if (isActivityPermissionGranted.value) {
                requestNotificationPermission()
            } else {
                // Need to request permission first
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    activityPermissionLauncher.launch(Manifest.permission.ACTIVITY_RECOGNITION)
                }
            }
        } else {
            stopBackgroundTracking()
        }
    }

    private fun startBackgroundTracking() {
        if (isActivityPermissionGranted.value) {
            StepTrackingService.startService(this)
            Toast.makeText(this, "Background step tracking started", Toast.LENGTH_SHORT).show()
        }
    }

    private fun stopBackgroundTracking() {
        StepTrackingService.stopService(this)
        Toast.makeText(this, "Background step tracking stopped", Toast.LENGTH_SHORT).show()
    }
}

