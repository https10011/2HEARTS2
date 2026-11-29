package com.twohearts.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import com.twohearts.app.ui.theme.LocalTwoHeartsColors
import java.time.LocalDate
import java.time.format.TextStyle

/** Printed day and month, paired with a full accessible date in the adjacent caption. */
@Composable
internal fun DateLeaf(date: LocalDate, modifier: Modifier = Modifier) {
    val colors = LocalTwoHeartsColors.current
    val locale = LocalConfiguration.current.locales[0]
    Column(
        modifier.clearAndSetSemantics {}.background(colors.surfaceWarm).padding(horizontal = 8.dp, vertical = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(date.month.getDisplayName(TextStyle.SHORT, locale), style = MaterialTheme.typography.labelMedium,
            color = colors.roseDeep)
        Text(date.dayOfMonth.toString(), style = MaterialTheme.typography.headlineMedium)
    }
}
