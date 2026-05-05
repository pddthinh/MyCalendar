package com.pddthinh.mycalendar.feature.calendar.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.pddthinh.mycalendar.data.ViewMode
import com.pddthinh.mycalendar.repository.DateTimeRepo
import com.pddthinh.mycalendar.repository.model.DateList
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class CalendarMonthModeViewModel @Inject constructor(
    application: Application, dtRepo: DateTimeRepo
) : AndroidViewModel(application) {

    private var _monthTitle: MutableStateFlow<String>
    private var _daysInMonth: MutableStateFlow<DateList>

    init {
        val inDate = dtRepo.todayFromEpoch
        _monthTitle = MutableStateFlow(dtRepo.toDateString(inDate, ViewMode.Month))
        _daysInMonth = MutableStateFlow(dtRepo.getDaysInMonth(inDate))
    }

    val monthTitle: StateFlow<String> = _monthTitle.asStateFlow()
    val daysInMonth: StateFlow<DateList> = _daysInMonth.asStateFlow()


}
