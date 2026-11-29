package com.twohearts.app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.annotation.DrawableRes
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import com.twohearts.app.ui.theme.TwoHeartsTokens

/**
 * ThEmptyState — empty feature state matching legacy EmptyState.tsx.
 * Visual, title, description, and optional action button.
 */
@Composable
fun ThEmptyState(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    visual: @Composable (() -> Unit)? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = TwoHeartsTokens.Spacing.space5, vertical = TwoHeartsTokens.Spacing.space8),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center,
    ) {
        if (visual != null) {
            visual()
            Spacer(modifier = Modifier.height(TwoHeartsTokens.Spacing.space4))
        }

        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.semantics { heading() },
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Start,
        )

        if (description != null) {
            Spacer(modifier = Modifier.height(TwoHeartsTokens.Spacing.space2))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Start,
                modifier = Modifier.widthIn(max = 320.dp),
            )
        }

        if (actionLabel != null && onAction != null) {
            Spacer(modifier = Modifier.height(TwoHeartsTokens.Spacing.space4))
            ThButton(
                onClick = onAction,
                text = actionLabel,
            )
        }
    }
}


/** Small editorial still lifes for empty collections, rendered from bundled vector paths. */
@Composable
internal fun CollectionPrint(@DrawableRes resource: Int) {
    Image(painterResource(resource), null, Modifier.widthIn(max = 212.dp).fillMaxWidth().height(108.dp))
}
