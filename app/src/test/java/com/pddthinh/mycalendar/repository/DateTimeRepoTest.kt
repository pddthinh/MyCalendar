package com.pddthinh.mycalendar.repository

import com.pddthinh.mycalendar.data.ViewMode
import com.pddthinh.mycalendar.repository.model.DayName
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import java.time.LocalDateTime
import java.time.Month
import java.time.format.DateTimeFormatter
import java.util.Locale

class DateTimeRepoTest {
    companion object {
        private const val INIT_DATE_STR = "05-May-2026 09:14 AM"
    }

    private var initDate: LocalDateTime? = null
    private var epochDay: Long? = null
    val dtRepo: DateTimeRepo

    init {
        try {
            initDate = LocalDateTime.parse(
                INIT_DATE_STR,
                DateTimeFormatter.ofPattern("dd-LLL-yyyy hh:mm a", Locale.US),
            )
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
        epochDay = initDate?.toLocalDate()?.toEpochDay()

        dtRepo = DateTimeRepo()
    }

    @Before
    fun setupAll() {
        Assert.assertNotNull(initDate)
        Assert.assertEquals(initDate?.dayOfMonth, 5)
        Assert.assertEquals(initDate?.month, Month.MAY)
        Assert.assertEquals(initDate?.year, 2026)
        Assert.assertEquals(initDate?.hour, 9)
        Assert.assertEquals(initDate?.minute, 14)
    }

    @Test
    fun test_getMonth() {
        Assert.assertEquals(dtRepo.getMonth(epochDay), Month.MAY.ordinal)
    }

    @Test
    fun test_toDateString() {
        mapOf(
            Pair(ViewMode.Day, "05-May-2026"),
            Pair(ViewMode.Week, "May-2026"),
            Pair(ViewMode.Month, "May-2026"),
        ).forEach { (mode, formattedDate) ->
            Assert.assertEquals(
                formattedDate,
                dtRepo.toDateString(epochDay!!, mode)
            )
        }
    }

    @Test
    fun test_getDaysInMonth() {
        val days = dtRepo.getDaysInMonth(epochDay!!)
        Assert.assertTrue(days.size % 7 == 0)

        var index = 0

        // 01-May-2026 -> Friday
        // 5 nulls at the beginning of the list
        repeat(5) {
            Assert.assertNull(days[index])
            index++
        }

        // Valid days
        repeat(31) { count ->
            val dateInfo = days[index]
            index++

            Assert.assertNotNull(dateInfo)
            Assert.assertEquals((count + 1).toString(), dateInfo!!.label)
            when (count) {
                0 -> Assert.assertEquals(DayName.Friday, dateInfo.dayName)
                30 -> Assert.assertEquals(DayName.Sunday, dateInfo.dayName)
            }
        }

        // 31-May-2026 -> Sunday
        // 6 nulls at the end of the list
        repeat(6) {
            Assert.assertNull(days[index])
            index++
        }

        Assert.assertEquals(index, days.size)
    }
}