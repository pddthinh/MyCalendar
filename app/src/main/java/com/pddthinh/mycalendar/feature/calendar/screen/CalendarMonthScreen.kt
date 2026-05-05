package com.pddthinh.mycalendar.feature.calendar.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pddthinh.mycalendar.data.ViewMode
import com.pddthinh.mycalendar.feature.calendar.viewmodel.CalendarMonthModeViewModel
import com.pddthinh.mycalendar.repository.DateTimeRepo
import com.pddthinh.mycalendar.repository.model.DateInfo
import com.pddthinh.mycalendar.repository.model.DateList
import com.pddthinh.mycalendar.repository.model.DayName
import com.pddthinh.mycalendar.shared.OnCallback
import com.pddthinh.mycalendar.shared.OnClick
import com.pddthinh.mycalendar.ui.composable.CalendarHeader

@Composable
fun CalendarMonthScreen(
    modifier: Modifier = Modifier,
    vm: CalendarMonthModeViewModel = viewModel(),
) {
    val monthTitle = vm.monthTitle.collectAsState().value
    val daysInMonth = vm.daysInMonth.collectAsState().value

    CalendarMonthView(
        monthTitle,
        daysInMonth,
        onNextMonth = {},
        onPrevMonth = {},
        onDateClicked = {},
        modifier = modifier,
    )
}

@Composable
private fun CalendarMonthView(
    monthTitle: String,
    daysInMonth: DateList,
    onPrevMonth: OnClick,
    onNextMonth: OnClick,
    onDateClicked: OnCallback<DateInfo>,
    modifier: Modifier = Modifier,
) {
    Column {
        CalendarHeader(
            monthTitle,
            onPrevClicked = onPrevMonth,
            onNextClicked = onNextMonth,
            modifier = modifier,
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(7)
        ) {
            // Header
            items(DayName.entries) { dayName ->
                Text(
                    dayName.name.take(3).uppercase(),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            // Detail days
            items(daysInMonth) { dateInfo ->
                CalendarDateCell(dateInfo, onDateClicked)
            }
        }
    }
}

@Composable
private fun CalendarDateCell(
    date: DateInfo?,
    onClicked: OnCallback<DateInfo>, //TODO:
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(2.dp),
        contentAlignment = Alignment.Center
    ) {
        if (date != null) {
            Text(
                text = date.label,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview
@Composable
private fun CalendarMonthViewPreview() {
    val mockRepo = DateTimeRepo()
    val initDate = mockRepo.todayFromEpoch

    CalendarMonthView(
        mockRepo.toDateString(initDate, ViewMode.Month),
        daysInMonth = mockRepo.getDaysInMonth(initDate),
        onNextMonth = {},
        onPrevMonth = {},
        onDateClicked = {},
    )
}