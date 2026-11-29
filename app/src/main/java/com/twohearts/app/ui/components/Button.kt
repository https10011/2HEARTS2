package com.twohearts.app.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.twohearts.app.ui.theme.LocalTwoHeartsColors
import com.twohearts.app.ui.theme.LocalTwoHeartsMotion
import com.twohearts.app.ui.theme.TwoHeartsTokens

/**
 * TwoHearts Button.
 *
 * Phase 1 rebuild. The previous implementation delegated straight to
 * Material's `Button`/`OutlinedButton`/`TextButton`, which meant:
 *  - the default container/elevation treatments leaked Material's look;
 *  - `SECONDARY` rendered no visible border because the token it inherited
 *    was 1.27:1 against the surface;
 *  - there was no loading or icon affordance, so screens faked both.
 *
 * It now renders one consistent control across all four variants so
 * primary, secondary and destructive actions read as one family.
 *
 * Variants:
 *  - [ButtonVariant.PRIMARY]   burgundy field — the screen's main action.
 *  - [ButtonVariant.SECONDARY] bordered, burgundy label. Safe alternative.
 *  - [ButtonVariant.GHOST]     no field or border; tertiary/dismissive.
 *  - [ButtonVariant.DANGER]    destructive field. Deliberately a different
 *    hue from burgundy so "delete" never reads as "confirm".
 */
@Composable
fun ThButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.PRIMARY,
    enabled: Boolean = true,
    full: Boolean = false,
    loading: Boolean = false,
    icon: ImageVector? = null,
    text: String,
) {
    val thColors = LocalTwoHeartsColors.current
    val motion = LocalTwoHeartsMotion.current

    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val focused by interactionSource.collectIsFocusedAsState()

    // Press feedback: a small, quick settle. Decorative, so it collapses
    // to nothing when reduced motion is on.
    val pressScale by animateFloatAsState(
        targetValue = if (pressed && !motion.reduced) 0.975f else 1f,
        animationSpec = if (motion.reduced) snap() else tween(TwoHeartsTokens.Duration.fast.toInt()),
        label = "th-button-press",
    )

    val isInteractive = enabled && !loading
    val disabled = !enabled && !loading
    val shape = RoundedCornerShape(if (variant == ButtonVariant.PRIMARY) 24.dp else 7.dp)

    val container = when {
        disabled && (variant == ButtonVariant.PRIMARY || variant == ButtonVariant.DANGER) ->
            thColors.surfaceWarm.takeOrElse { MaterialTheme.colorScheme.surfaceVariant }
        variant == ButtonVariant.PRIMARY -> thColors.primaryAction.takeOrElse { MaterialTheme.colorScheme.primary }
        variant == ButtonVariant.DANGER -> thColors.error
        else -> Color.Transparent
    }
    val contentColor = when (variant) {
        ButtonVariant.PRIMARY -> thColors.onPrimaryAction.takeOrElse { MaterialTheme.colorScheme.onPrimary }
        ButtonVariant.DANGER -> MaterialTheme.colorScheme.onError
        ButtonVariant.SECONDARY, ButtonVariant.GHOST -> MaterialTheme.colorScheme.primary
    }
    val border = when {
        isInteractive && focused -> BorderStroke(TwoHeartsTokens.Border.strong, contentColor)
        variant == ButtonVariant.SECONDARY -> BorderStroke(
            TwoHeartsTokens.Border.hairline,
            if (isInteractive) thColors.borderStrong else thColors.borderSubtle,
        )
        else -> null
    }

    val effectiveContent = if (disabled) {
        thColors.textTertiary.takeOrElse { MaterialTheme.colorScheme.onSurfaceVariant }
    } else {
        contentColor
    }

    Box(
        modifier = modifier
            .then(if (full) Modifier.fillMaxWidth() else Modifier)
            .heightIn(min = TwoHeartsTokens.Dimensions.touchTargetMin)
            .widthIn(min = TwoHeartsTokens.Dimensions.touchTargetMin)
            .scale(pressScale)
            .clip(shape)
            .background(container, shape)
            .then(if (border != null) Modifier.border(border, shape) else Modifier)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = contentColor),
                enabled = isInteractive,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(
                horizontal = if (full) 16.dp else 18.dp,
                vertical = TwoHeartsTokens.Spacing.space3,
            ),
        contentAlignment = Alignment.Center,
    ) {
        val hasActionEnd = full && variant == ButtonVariant.PRIMARY && !loading
        Row(
            modifier = if (hasActionEnd) Modifier.fillMaxWidth() else Modifier,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            if (loading && motion.reduced) {
                Icon(ThIcons.Clock, contentDescription = null, tint = effectiveContent, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(TwoHeartsTokens.Spacing.space2))
            } else if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    color = effectiveContent,
                    strokeWidth = 2.dp,
                )
                Spacer(modifier = Modifier.width(TwoHeartsTokens.Spacing.space2))
            } else if (icon != null && !hasActionEnd) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = effectiveContent,
                    modifier = Modifier.size(19.dp),
                )
                Spacer(modifier = Modifier.width(TwoHeartsTokens.Spacing.space2))
            }

            Text(
                text = text,
                modifier = if (hasActionEnd) Modifier.weight(1f) else Modifier,
                style = MaterialTheme.typography.labelLarge,
                color = effectiveContent,
                textAlign = if (hasActionEnd) TextAlign.Start else TextAlign.Center,
            )
            if (hasActionEnd) {
                Spacer(Modifier.width(12.dp))
                Box(Modifier.size(26.dp).background(effectiveContent.copy(alpha = .16f), CircleShape),
                    contentAlignment = Alignment.Center) {
                    Icon(icon ?: ThIcons.ChevronRight, null, Modifier.size(18.dp), tint = effectiveContent)
                }
            }
        }
    }
}

enum class ButtonVariant {
    PRIMARY,
    SECONDARY,
    GHOST,
    DANGER,
}

/**
 * ThQuietButton — a borderless, low-emphasis text action used inline inside
 * cards and section headers ("See all", "Edit"). It shares the minimum
 * touch target with [ThButton] and uses a quieter appearance.
 */
@Composable
fun ThQuietButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    contentColor: Color = MaterialTheme.colorScheme.primary,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    Box(
        modifier = modifier
            .heightIn(min = TwoHeartsTokens.Dimensions.touchTargetMin)
            .widthIn(min = TwoHeartsTokens.Dimensions.touchTargetMin)
            .clip(RoundedCornerShape(TwoHeartsTokens.Radius.sm))
            .alpha(if (pressed) 0.6f else 1f)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(
                horizontal = TwoHeartsTokens.Spacing.space2,
                vertical = TwoHeartsTokens.Spacing.space1,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = if (enabled) contentColor else contentColor.copy(alpha = 0.45f),
            textAlign = TextAlign.Center,
        )
    }
}
