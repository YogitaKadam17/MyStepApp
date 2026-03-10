package com.self.mysteps.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.self.mysteps.service.StepTrackingService

/**
 * Receiver that restarts step tracking service after device boot
 */
class BootReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "BootReceiver"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            Log.d(TAG, "Boot completed - checking if service should restart")

            // Check if tracking was enabled (you can store this in SharedPreferences)
            val prefs = context.getSharedPreferences("step_prefs", Context.MODE_PRIVATE)
            val isTrackingEnabled = prefs.getBoolean("background_tracking_enabled", false)

            if (isTrackingEnabled) {
                Log.d(TAG, "Restarting step tracking service")
                StepTrackingService.startService(context)
            }
        }
    }
}
