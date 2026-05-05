package com.pddthinh.mycalendar.feature.calendar.state

import com.pddthinh.mycalendar.repository.model.DateList

data class MonthModeUiState(
    /**
     * The month view's title, ex: "May 2026"
     */
    val title: String,

    /**
     * Today in epoch day
     */
    val today: Long,

    /**
     * Null-padded days in this month that exactly fit the 7-day grid view
     */
    val daysInMonth: DateList = emptyList()
)
