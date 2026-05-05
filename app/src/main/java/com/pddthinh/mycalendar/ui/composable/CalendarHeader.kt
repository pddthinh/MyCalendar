package com.pddthinh.mycalendar.ui.composable

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.pddthinh.mycalendar.shared.OnClick

@Composable
fun CalendarHeader(
    label: String,
    onPrevClicked: OnClick,
    onNextClicked: OnClick,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onPrevClicked,
            modifier = modifier,
        ) {
            Text(text = "<", fontWeight = FontWeight.Bold, fontSize = 25.sp)
        }

        Text(
            text = label,
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            textAlign = TextAlign.Center,
            modifier = modifier.weight(1f),
        )

        IconButton(
            onNextClicked,
            modifier = modifier,
        ) {
            Text(text = ">", fontWeight = FontWeight.Bold, fontSize = 25.sp)
        }
    }
}

@Preview
@Composable
private fun CalendarHeaderPreview() {
    CalendarHeader(
        "04-May-2026",
        {},
        {}
    )
}