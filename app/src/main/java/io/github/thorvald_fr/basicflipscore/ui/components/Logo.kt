package io.github.thorvald_fr.basicflipscore.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.thorvald_fr.basicflipscore.R
import io.github.thorvald_fr.basicflipscore.ui.theme.CardRed
import io.github.thorvald_fr.basicflipscore.ui.theme.CardTeal
import io.github.thorvald_fr.basicflipscore.ui.theme.CardYellow

/**
 * Two tilted, overlapping "cards" standing in for a flipped pair, next to the wordmark.
 * No literal numeral glyph is drawn — the motif alone carries the "flip" idea.
 */
@Composable
fun AppLogo(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .width(72.dp)
                .height(60.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(width = 40.dp, height = 54.dp)
                    .align(Alignment.Center)
                    .offset(x = (-8).dp)
                    .graphicsLayer(rotationZ = -12f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(CardTeal),
            )
            Box(
                modifier = Modifier
                    .size(width = 40.dp, height = 54.dp)
                    .align(Alignment.Center)
                    .offset(x = 8.dp)
                    .graphicsLayer(rotationZ = 12f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(CardYellow),
            ) {
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .align(Alignment.Center)
                        .clip(RoundedCornerShape(3.dp))
                        .background(CardRed),
                )
            }
        }
        Column(modifier = Modifier.padding(start = 12.dp)) {
            Text(
                text = stringResource(R.string.logo_title),
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = stringResource(R.string.logo_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
