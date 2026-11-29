package com.twohearts.app.ui.screens.yuki

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.twohearts.app.data.game.YukiAction
import com.twohearts.app.ui.components.ThButton
import com.twohearts.app.ui.components.ThIcons
import com.twohearts.app.ui.components.UtilityGroup

private data class CareControl(val action: YukiAction, val icon: ImageVector)

private val everydayCare = listOf(
    CareControl(YukiAction.FEED, Icons.Outlined.Restaurant),
    CareControl(YukiAction.PLAY, ThIcons.Play),
    CareControl(YukiAction.PET, ThIcons.Heart),
)
private val quietCare = listOf(
    CareControl(YukiAction.DRINK, Icons.Outlined.WaterDrop),
    CareControl(YukiAction.CLEAN, Icons.Outlined.Brush),
    CareControl(YukiAction.SLEEP, Icons.Outlined.Bedtime),
)

@Composable
internal fun YukiActions(sleeping: Boolean, busy: Boolean, onAction: (YukiAction) -> Unit) {
    if (sleeping) {
        ThButton(
            { onAction(YukiAction.WAKE) }, enabled = !busy, icon = Icons.Outlined.WbSunny, text = "Wake Yuki", full = true,
        )
    } else {
        UtilityGroup("Care") {
            BoxWithConstraints(Modifier.fillMaxWidth()) {
                val columns = if (maxWidth < 298.dp || LocalDensity.current.fontScale >= 1.5f) 2 else 3
                Column {
                    (everydayCare + quietCare).chunked(columns).forEach { row ->
                        Row(Modifier.fillMaxWidth()) {
                            row.forEach { control ->
                                Column(
                                    Modifier.weight(1f).clickable(enabled = !busy, role = Role.Button) { onAction(control.action) }
                                        .padding(horizontal = 4.dp, vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Box(Modifier.size(34.dp).background(MaterialTheme.colorScheme.surfaceVariant, CircleShape),
                                        contentAlignment = Alignment.Center) {
                                        Icon(control.icon, null, Modifier.size(19.dp), tint = MaterialTheme.colorScheme.primary)
                                    }
                                    Text(control.action.label, style = MaterialTheme.typography.labelLarge, textAlign = TextAlign.Center,
                                        color = if (busy) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
