package com.self.mysteps.data.sensor

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log

class StepSensorDataSource(
    context: Context,
    private val onStepChanged: (Int) -> Unit
) : SensorEventListener {

    companion object {
        private const val TAG = "StepSensor"
    }

    private val sensorManager =
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    private val stepSensor: Sensor? =
        sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

    // Check if sensor is available on this device
    val isSensorAvailable: Boolean
        get() = stepSensor != null

    fun start(): Boolean {
        if (stepSensor == null) {
            Log.e(TAG, "Step counter sensor NOT available on this device")
            return false
        }

        val registered = sensorManager.registerListener(
            this,
            stepSensor,
            SensorManager.SENSOR_DELAY_NORMAL
        )

        if (registered) {
            Log.d(TAG, "Step sensor listener registered successfully")
        } else {
            Log.e(TAG, "Failed to register step sensor listener")
        }

        return registered
    }

    fun stop() {
        sensorManager.unregisterListener(this)
        Log.d(TAG, "Step sensor listener unregistered")
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        Log.d(TAG, "Sensor accuracy changed: $accuracy")
    }

    override fun onSensorChanged(event: SensorEvent) {
        val totalStepsFromBoot = event.values[0].toInt()
        Log.d(TAG, "Sensor event - Total steps from boot: $totalStepsFromBoot")
        onStepChanged(totalStepsFromBoot)
    }
}