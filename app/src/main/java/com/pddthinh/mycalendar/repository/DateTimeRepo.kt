package com.pddthinh.mycalendar.repository

import com.pddthinh.mycalendar.data.ViewMode
import com.pddthinh.mycalendar.repository.model.DateInfo
import com.pddthinh.mycalendar.repository.model.DateList
import com.pddthinh.mycalendar.repository.model.DayName
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class DateTimeRepo {

    val todayFromEpoch: Long = LocalDate.now().toEpochDay()

    fun toDateString(date: Long, mode: ViewMode): String =
        toLocalDate(date).format(mode.toDateTimeFormatter())

    fun getDaysInMonth(inDate: Long): DateList {
        val lDate = toLocalDate(inDate)
        val firstDayOfMonth = lDate.withDayOfMonth(1)

        // Sunday-starting week: Sunday = 0, ..., Saturday = 6
        // java.time.DayOfWeek: Monday = 1, ..., Sunday = 7
        val leadingNulls = firstDayOfMonth.dayOfWeek.value % 7

        val days: MutableList<DateInfo?> = mutableListOf()

        repeat(leadingNulls) {
            days.add(null)
        }

        (1..lDate.lengthOfMonth()).forEach { dayOfMonth ->
            val date = lDate.withDayOfMonth(dayOfMonth)
            days.add(
                DateInfo(
                    label = dayOfMonth.toString(),
                    date = date.toEpochDay(),
                    dayName = date.dayOfWeek.toDayName()
                )
            )
        }

        // Add trailing nulls to complete the last week (total size multiple of 7)
        while (days.size % 7 != 0) {
            days.add(null)
        }

        return days
    }
    fun nextMonth(inDate: Long) = toLocalDate(inDate).plusMonths(1).toEpochDay()
    fun prevMonth(inDate: Long) = toLocalDate(inDate).minusMonths(1).toEpochDay()

    private fun toLocalDate(from: Long?) = LocalDate.ofEpochDay(from ?: todayFromEpoch)
}

private fun DayOfWeek.toDayName(): DayName = when (this) {
    DayOfWeek.SUNDAY -> DayName.Sunday
    DayOfWeek.MONDAY -> DayName.Monday
    DayOfWeek.TUESDAY -> DayName.Tuesday
    DayOfWeek.WEDNESDAY -> DayName.Wednesday
    DayOfWeek.THURSDAY -> DayName.Thursday
    DayOfWeek.FRIDAY -> DayName.Friday
    DayOfWeek.SATURDAY -> DayName.Saturday
}

private fun ViewMode.toDateTimeFormatter(): DateTimeFormatter = when (this) {
    ViewMode.Day -> DateTimeFormatter.ofPattern("dd LLL yyyy")
    ViewMode.Month, ViewMode.Week -> DateTimeFormatter.ofPattern("LLL yyyy")
}