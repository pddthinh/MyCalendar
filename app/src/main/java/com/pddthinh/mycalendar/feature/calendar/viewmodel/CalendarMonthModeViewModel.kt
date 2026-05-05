package com.pddthinh.mycalendar.feature.calendar.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import com.pddthinh.mycalendar.data.ViewMode
import com.pddthinh.mycalendar.feature.calendar.state.MonthModeUiState
import com.pddthinh.mycalendar.repository.DateTimeRepo
import com.pddthinh.mycalendar.repository.model.DateInfo
import com.pddthinh.mycalendar.shared.TAG
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CalendarMonthModeViewModel @Inject constructor(
    application: Application,
    val dtRepo: DateTimeRepo,
) : AndroidViewModel(application) {

    val today = dtRepo.todayFromEpoch
    private var currentDate = today
    private var _uiState: MutableStateFlow<MonthModeUiState>

    init {
        _uiState = MutableStateFlow(refreshUiState())
    }

    val uiState: StateFlow<MonthModeUiState> = _uiState.asStateFlow()

    fun onPrevMonthClicked() {
        currentDate = dtRepo.prevMonth(currentDate)
        _uiState.update { refreshUiState() }
    }

    fun onNextMonthClicked() {
        currentDate = dtRepo.nextMonth(currentDate)
        _uiState.update { refreshUiState() }
    }

    fun onDateClicked(dateInfo: DateInfo) {
        Log.i(TAG, "Clicked on date: $dateInfo")
    }

    private fun refreshUiState(): MonthModeUiState = MonthModeUiState(
        title = dtRepo.toDateString(currentDate, ViewMode.Month),
        today = today,
        daysInMonth = dtRepo.getDaysInMonth(currentDate)
    )
}
