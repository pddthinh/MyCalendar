package com.pddthinh.mycalendar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pddthinh.mycalendar.feature.calendar.screen.CalendarMonthScreen
import com.pddthinh.mycalendar.ui.composable.AppContainer
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppContainer { modifier ->
                CalendarMonthScreen(
                    modifier = modifier
                )
            }
        }
    }
}
