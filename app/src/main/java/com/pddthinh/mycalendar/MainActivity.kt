package com.pddthinh.mycalendar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.pddthinh.mycalendar.ui.composable.CalendarHeader
import com.pddthinh.mycalendar.ui.theme.MyCalendarTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCalendarTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalendarHeader(
                        label = "04 - May - 2026",
                        onPrevClicked = {},
                        onNextClicked = {},
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}
