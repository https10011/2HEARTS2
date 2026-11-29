package com.twohearts.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.twohearts.app.ui.theme.LocalTwoHeartsColors
import com.twohearts.app.ui.theme.TwoHeartsTokens

/** A semantic status message aligned to the content it describes. */
@Composable
fun ThStatusBanner(
    variant: StatusVariant,
    text: String,
    modifier: Modifier = Modifier,
) {
    val thColors = LocalTwoHeartsColors.current

    val icon = when (variant) {
        StatusVariant.ERROR -> ThIcons.Close
        StatusVariant.SUCCESS -> ThIcons.CheckCircle
        StatusVariant.WARNING -> ThIcons.Info
        StatusVariant.INFO -> ThIcons.Info
    }
    val bgColor = when (variant) {
        StatusVariant.ERROR -> thColors.errorBg
        StatusVariant.SUCCESS -> thColors.successBg
        StatusVariant.WARNING -> thColors.warningBg
        StatusVariant.INFO -> thColors.infoBg
    }
    val accentColor = when (variant) {
        StatusVariant.ERROR -> thColors.error
        StatusVariant.SUCCESS -> thColors.success
        StatusVariant.WARNING -> thColors.warning
        StatusVariant.INFO -> thColors.info
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(bgColor)
            .drawBehind {
                val rule = 3.dp.toPx()
                val x = if (layoutDirection == LayoutDirection.Ltr) rule / 2 else size.width - rule / 2
                drawLine(accentColor, Offset(x, 0f), Offset(x, size.height), rule)
            }
            .semantics(mergeDescendants = true) { liveRegion = LiveRegionMode.Polite }
            .padding(
                horizontal = TwoHeartsTokens.Spacing.space4,
                vertical = TwoHeartsTokens.Spacing.space3,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(TwoHeartsTokens.Spacing.space3))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = accentColor,
        )
    }
}

enum class StatusVariant {
    ERROR,
    SUCCESS,
    WARNING,
    INFO,
}
