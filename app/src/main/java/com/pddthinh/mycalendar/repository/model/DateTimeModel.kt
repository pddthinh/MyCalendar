package com.pddthinh.mycalendar.repository.model

data class DateInfo(
    /**
     * The label of the date
     */
    val label: String,

    /**
     * The day from epoch
     */
    val date: Long,

    /**
     * The day name in a week
     */
    val dayName: DayName
) {
    override fun toString() = label
}
typealias DateList = List<DateInfo?>