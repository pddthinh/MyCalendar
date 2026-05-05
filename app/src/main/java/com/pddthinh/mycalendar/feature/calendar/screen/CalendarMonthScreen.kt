package com.pddthinh.mycalendar.feature.calendar.screen

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pddthinh.mycalendar.data.ViewMode
import com.pddthinh.mycalendar.feature.calendar.state.MonthModeUiState
import com.pddthinh.mycalendar.feature.calendar.viewmodel.CalendarMonthModeViewModel
import com.pddthinh.mycalendar.repository.DateTimeRepo
import com.pddthinh.mycalendar.repository.model.DateInfo
import com.pddthinh.mycalendar.repository.model.DayName
import com.pddthinh.mycalendar.shared.OnCallback
import com.pddthinh.mycalendar.shared.OnClick
import com.pddthinh.mycalendar.ui.composable.AppContainer
import com.pddthinh.mycalendar.ui.composable.CalendarHeader

/**
 * The Calendar screen in Month view mode
 */
@Composable
fun CalendarMonthScreen(
    modifier: Modifier = Modifier,
    vm: CalendarMonthModeViewModel = viewModel(),
) {
    val uiState = vm.uiState.collectAsState().value

    CalendarMonthView(
        uiState,
        onNextMonth = vm::onNextMonthClicked,
        onPrevMonth = vm::onPrevMonthClicked,
        onDateClicked = vm::onDateClicked,
        modifier = modifier,
    )
}

@Composable
private fun CalendarMonthView(
    state: MonthModeUiState,
    onPrevMonth: OnClick,
    onNextMonth: OnClick,
    onDateClicked: OnCallback<DateInfo>,
    modifier: Modifier = Modifier,
) {
    Column {
        CalendarHeader(
            state.title,
            onPrevClicked = onPrevMonth,
            onNextClicked = onNextMonth,
            modifier = modifier,
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(7)
        ) {
            // Header
            items(DayName.entries) { dayName ->
                Text(
                    dayName.name.take(3).uppercase(),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = dayName.color(),
                )
            }

            // Detail days
            items(state.daysInMonth) { dateInfo ->
                CalendarDateCell(
                    dateInfo,
                    today = state.today,
                    onDateClicked
                )
            }
        }
    }
}

@Composable
private fun CalendarDateCell(
    date: DateInfo?,
    today: Long,
    onClicked: OnCallback<DateInfo>,
    modifier: Modifier = Modifier,
) {
    val boxModifier = modifier
        .aspectRatio(1f)
        .padding(2.dp)
        .then(
            date?.let {
                var md = Modifier.clickable { onClicked(date) }
                if (today == it.date) {
                    md = md.background(MaterialTheme.colorScheme.primaryContainer)
                }
                md
            } ?: Modifier
        )

    Box(
        modifier = boxModifier, contentAlignment = Alignment.Center
    ) {
        if (date != null) {
            Text(
                text = date.label,
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 20.sp,
                fontWeight = when (date.dayName) {
                    DayName.Saturday, DayName.Sunday -> FontWeight.Bold
                    else -> null
                },
                color = date.dayName.color(),
            )
        }
    }
}

@Composable
private fun DayName.color() = when (this) {
    DayName.Saturday, DayName.Sunday -> MaterialTheme.colorScheme.tertiary
    else -> Color.Unspecified
}

//region Preview

@Preview(
    name = "Dark Mode",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun CalendarMonthViewPreview() {
    AppContainer {
        val mockRepo = DateTimeRepo()
        val initDate = mockRepo.todayFromEpoch

        CalendarMonthView(
            MonthModeUiState(
                mockRepo.toDateString(initDate, ViewMode.Month),
                today = initDate,
                mockRepo.getDaysInMonth(initDate),
            ),
            onNextMonth = {},
            onPrevMonth = {},
            onDateClicked = {},
        )
    }
}
//endregion
