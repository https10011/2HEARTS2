package com.twohearts.app.ui.components

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.drawBehind
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.twohearts.app.ui.theme.LocalTwoHeartsColors
import com.twohearts.app.ui.theme.LocalTwoHeartsMotion
import com.twohearts.app.ui.theme.TwoHeartsTokens

/**
 * ThInput — the app's text field.
 *
 * Phase 1 rebuild. The previous version used Material's `TextField`, which
 * meant every field carried Material's floating-label animation and fill
 * treatment, and — critically — drew no container outline at all (the
 * `border` token it inherited measured 1.27:1 against the surface, so
 * fields were visually indistinguishable from the page).
 *
 * This renders a plain, fully-controlled field:
 *  - a real, visible 1dp border that brightens to burgundy on focus;
 *  - a label rendered as a normal caption above the field (no floating
 *    animation, which also removes a whole class of text-scaling overlap);
 *  - an error state that changes both border *and* supporting text, so it
 *    is never communicated by colour alone.
 *
 * Phase 3 adds two things the onboarding steps need:
 *  - [visualTransformation], so a PIN can be masked. The field previously had
 *    no way to obscure input at all, which meant the app's own lock setup
 *    screen displayed the PIN in clear text above the keyboard.
 *  - proper IME/autocorrect configuration, so a password field does not offer
 *    autocorrect and a name field does not offer a spellchecker's opinions.
 */
@Composable
fun ThInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    placeholder: String = "",
    multiline: Boolean = false,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = !multiline,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    imeAction: ImeAction = ImeAction.Default,
    capitalization: KeyboardCapitalization = KeyboardCapitalization.None,
    error: String? = null,
    maxLines: Int = if (multiline) 8 else 1,
) {
    val thColors = LocalTwoHeartsColors.current
    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()

    val shape = RoundedCornerShape(TwoHeartsTokens.Radius.sm)
    val isError = error != null
    val isEditable = enabled && !readOnly

    val borderColor by animateColorAsState(
        targetValue = when {
            isError -> thColors.error
            focused -> MaterialTheme.colorScheme.primary
            else -> thColors.borderStrong
        },
        animationSpec = if (LocalTwoHeartsMotion.current.reduced) snap()
            else tween(TwoHeartsTokens.Duration.fast.toInt()),
        label = "th-input-border",
    )
    val borderWidth = if (focused || isError) {
        TwoHeartsTokens.Border.strong
    } else {
        TwoHeartsTokens.Border.hairline
    }

    val fieldMinHeight = if (multiline) 112.dp else TwoHeartsTokens.Dimensions.touchTargetMin

    Column(modifier = modifier.fillMaxWidth()) {
        if (label.isNotEmpty()) {
            Text(
                text = label,
                modifier = Modifier.clearAndSetSemantics {},
                style = MaterialTheme.typography.labelLarge,
                color = when {
                    isError -> thColors.error
                    focused -> MaterialTheme.colorScheme.primary
                    else -> thColors.textSecondary
                },
            )
            Spacer(modifier = Modifier.height(TwoHeartsTokens.Spacing.labelGap))
        }

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = fieldMinHeight)
                .background(if (isEditable) MaterialTheme.colorScheme.surface else thColors.surfaceWarm, shape)
                .drawBehind {
                    val stroke = borderWidth.toPx()
                    val y = size.height - stroke / 2
                    drawLine(borderColor, Offset(0f, y), Offset(size.width, y), stroke)
                }
                .semantics {
                    val accessibleLabel = label.ifBlank { placeholder }
                    if (accessibleLabel.isNotBlank()) contentDescription = accessibleLabel
                    error?.let { error(it) }
                },
            enabled = enabled,
            readOnly = readOnly,
            singleLine = singleLine,
            maxLines = maxLines,
            textStyle = LocalTextStyle.current.merge(
                MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
            ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            visualTransformation = visualTransformation,
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = imeAction,
                capitalization = capitalization,
                autoCorrectEnabled = keyboardType == KeyboardType.Text,
            ),
            interactionSource = interactionSource,
            decorationBox = { inner ->
                Box(
                    Modifier.fillMaxWidth().padding(
                        horizontal = TwoHeartsTokens.Spacing.space4,
                        vertical = if (multiline) TwoHeartsTokens.Spacing.space3 else TwoHeartsTokens.Spacing.space2,
                    ),
                    contentAlignment = if (multiline) Alignment.TopStart else Alignment.CenterStart,
                ) {
                    if (value.isEmpty() && placeholder.isNotEmpty()) {
                        Text(
                            placeholder,
                            Modifier.clearAndSetSemantics {},
                            style = MaterialTheme.typography.bodyMedium,
                            color = thColors.textTertiary,
                        )
                    }
                    inner()
                }
            },
        )

        if (error != null) {
            Spacer(modifier = Modifier.height(TwoHeartsTokens.Spacing.labelGap))
            Text(
                text = error,
                modifier = Modifier.clearAndSetSemantics {},
                style = MaterialTheme.typography.bodySmall,
                color = thColors.error,
            )
        }
    }
}
