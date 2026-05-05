package com.pddthinh.mycalendar.ui.composable

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.pddthinh.mycalendar.ui.theme.MyCalendarTheme

/**
 * The app container that has theme applied
 */
@Composable
fun AppContainer(
    modifier: Modifier = Modifier,
    content: @Composable (Modifier) -> Unit,
) {
    MyCalendarTheme(dynamicColor = false) {
        Scaffold(
            modifier = modifier.fillMaxSize()
        ) { innerPadding ->
            content(modifier.padding(innerPadding))
        }
    }
}