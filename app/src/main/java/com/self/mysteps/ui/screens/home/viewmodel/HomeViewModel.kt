package com.self.mysteps.ui.screens.home.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.self.mysteps.data.repository.StepRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject


@HiltViewModel
@RequiresApi(Build.VERSION_CODES.O)
class HomeViewModel @Inject constructor(
    private val repository: StepRepository
) : ViewModel() {

    companion object {
        private const val TAG = "HomeViewModel"
    }

    private val _todaySteps = MutableStateFlow(0)
    val todaySteps: StateFlow<Int> = _todaySteps

    init {
        Log.d(TAG, "HomeViewModel initialized")
        observeSteps()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onSensorUpdate(totalStepsFromBoot: Int) {
        Log.d(TAG, "onSensorUpdate called with: $totalStepsFromBoot")
        viewModelScope.launch {
            repository.onNewSensorValue(totalStepsFromBoot)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun observeSteps() {
        viewModelScope.launch {
            repository.observeAllSteps()
                .collect { list ->
                    val today = LocalDate.now().toString()
                    val todayEntry = list.firstOrNull { it.date == today }
                    val steps = todayEntry?.steps ?: 0
                    Log.d(TAG, "observeSteps: date=$today, steps=$steps, entries=${list.size}")
                    _todaySteps.value = steps
                }
        }
    }
}