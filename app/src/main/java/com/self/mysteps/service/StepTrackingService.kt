package com.self.mysteps.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import com.self.mysteps.MainActivity
import com.self.mysteps.R
import com.self.mysteps.data.local.DailyStepEntity
import com.self.mysteps.data.local.StepDatabase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@AndroidEntryPoint
class StepTrackingService : Service(), SensorEventListener {

    companion object {
        private const val TAG = "StepTrackingService"
        private const val NOTIFICATION_ID = 1001
        private const val CHANNEL_ID = "step_tracking_channel"

        // Actions
        const val ACTION_START = "com.self.mysteps.START_TRACKING"
        const val ACTION_STOP = "com.self.mysteps.STOP_TRACKING"

        fun startService(context: Context) {
            val intent = Intent(context, StepTrackingService::class.java).apply {
                action = ACTION_START
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun stopService(context: Context) {
            val intent = Intent(context, StepTrackingService::class.java).apply {
                action = ACTION_STOP
            }
            context.startService(intent)
        }
    }

    @Inject
    lateinit var database: StepDatabase

    private var sensorManager: SensorManager? = null
    private var stepSensor: Sensor? = null

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private var currentSteps = 0

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Service onCreate")

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        stepSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

        if (stepSensor == null) {
            Log.e(TAG, "Step counter sensor not available!")
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "onStartCommand: action=${intent?.action}")

        when (intent?.action) {
            ACTION_START -> startTracking()
            ACTION_STOP -> stopTracking()
        }

        // Restart service if killed by system
        return START_STICKY
    }

    private fun startTracking() {
        Log.d(TAG, "Starting step tracking")

        // Create notification channel (required for Android 8+)
        createNotificationChannel()

        // Start as foreground service with notification
        startForeground(NOTIFICATION_ID, createNotification(currentSteps))

        // Register sensor listener
        stepSensor?.let { sensor ->
            val registered = sensorManager?.registerListener(
                this,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            ) ?: false
            Log.d(TAG, "Sensor listener registered: $registered")
        }
    }

    private fun stopTracking() {
        Log.d(TAG, "Stopping step tracking")
        sensorManager?.unregisterListener(this)
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Step Tracking",
                NotificationManager.IMPORTANCE_LOW // Low importance = no sound
            ).apply {
                description = "Shows your step count"
                setShowBadge(false)
            }

            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun createNotification(steps: Int): Notification {
        // Intent to open app when notification is tapped
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Stop action button
        val stopIntent = PendingIntent.getService(
            this,
            0,
            Intent(this, StepTrackingService::class.java).apply { action = ACTION_STOP },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Step Tracking Active")
            .setContentText("Today's steps: $steps")
            .setSmallIcon(R.drawable.ic_settings) // You can change this icon
            .setOngoing(true)
            .setContentIntent(pendingIntent)
            .addAction(0, "Stop", stopIntent)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    private fun updateNotification(steps: Int) {
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.notify(NOTIFICATION_ID, createNotification(steps))
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onSensorChanged(event: SensorEvent) {
        val totalStepsFromBoot = event.values[0].toInt()
        Log.d(TAG, "Sensor changed: totalStepsFromBoot=$totalStepsFromBoot")

        serviceScope.launch {
            saveStepsToDatabase(totalStepsFromBoot)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private suspend fun saveStepsToDatabase(totalStepsFromBoot: Int) {
        val today = LocalDate.now().toString()
        val dao = database.stepDao()

        val todayEntry = dao.getStepsForDate(today)

        if (todayEntry == null) {
            // First reading today - set baseline
            dao.insertSteps(
                DailyStepEntity(
                    date = today,
                    baseline = totalStepsFromBoot,
                    steps = 0,
                    lastUpdated = System.currentTimeMillis()
                )
            )
            currentSteps = 0
        } else {
            // Calculate daily steps
            val dailySteps = (totalStepsFromBoot - todayEntry.baseline).coerceAtLeast(0)
            dao.insertSteps(
                todayEntry.copy(
                    steps = dailySteps,
                    lastUpdated = System.currentTimeMillis()
                )
            )
            currentSteps = dailySteps
        }

        // Update notification with current steps
        updateNotification(currentSteps)
        Log.d(TAG, "Steps saved: $currentSteps")
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        Log.d(TAG, "Sensor accuracy changed: $accuracy")
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Service onDestroy")
        sensorManager?.unregisterListener(this)
        serviceScope.cancel()
    }
}
