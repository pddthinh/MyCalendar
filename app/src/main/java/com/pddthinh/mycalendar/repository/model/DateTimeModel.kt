package com.pddthinh.mycalendar.repository.model

data class DateInfo(val label: String, val date: Long, val dayName: DayName)
typealias DateList = List<DateInfo?>