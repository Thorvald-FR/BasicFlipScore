package io.github.thorvald_fr.basicflipscore.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.thorvald_fr.basicflipscore.BuildConfig
import io.github.thorvald_fr.basicflipscore.R
import io.github.thorvald_fr.basicflipscore.ui.components.AppLogo
import io.github.thorvald_fr.basicflipscore.ui.components.SparkleOverlay
import io.github.thorvald_fr.basicflipscore.ui.components.PlayerRow
import io.github.thorvald_fr.basicflipscore.ui.theme.CardOrange
import io.github.thorvald_fr.basicflipscore.ui.theme.CardTeal
import io.github.thorvald_fr.basicflipscore.ui.theme.CardYellow
import io.github.thorvald_fr.basicflipscore.ui.theme.Ink

private const val LIBERAPAY_URL = "https://liberapay.com/Thorvald-FR"
private const val GITHUB_SPONSORS_URL = "https://github.com/sponsors/Thorvald-FR"

@Composable
fun ScoreScreen(viewModel: GameViewModel = viewModel()) {
    val winner = viewModel.winner
    val isGameOver = winner != null
    var showLicense by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.systemBars)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp),
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    AppLogo()
                    OverflowMenu(onShowLicense = { showLicense = true })
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                    TargetScoreField(
                        viewModel = viewModel,
                        locked = isGameOver,
                        modifier = Modifier.weight(1f),
                    )
                    RoundsPlayedIndicator(count = viewModel.roundsPlayed)
                }
            }

            if (winner != null) {
                item {
                    Text(
                        text = stringResource(R.string.winner_banner, winner.name),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }

            items(viewModel.players, key = { it.id }) { player ->
                PlayerRow(
                    player = player,
                    isWinner = isGameOver && player === winner,
                    isLocked = isGameOver,
                    canRemove = viewModel.players.size > GameViewModel.MIN_PLAYERS,
                    onRemove = { viewModel.removePlayer(player) },
                )
            }

            item {
                if (isGameOver) {
                    NewGameButton(onClick = { viewModel.startNewGame() })
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        AddPlayerButton(
                            onClick = { viewModel.addPlayer() },
                            modifier = Modifier.weight(1f),
                        )
                        EndRoundButton(onClick = { viewModel.endRound() })
                    }
                }
            }
        }

        if (isGameOver) {
            SparkleOverlay(modifier = Modifier.fillMaxSize())
        }

        if (isGameOver && viewModel.players.size >= 3) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                PodiumCard(players = viewModel.players)
            }
        }
    }

    if (showLicense) {
        LicenseDialog(onDismiss = { showLicense = false })
    }
}

@Composable
private fun OverflowMenu(onShowLicense: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = stringResource(R.string.menu_open),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_license)) },
                onClick = {
                    expanded = false
                    onShowLicense()
                },
            )
            if (BuildConfig.SHOW_DONATE) {
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.menu_support_liberapay)) },
                    onClick = {
                        expanded = false
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(LIBERAPAY_URL)))
                    },
                )
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.menu_support_github_sponsors)) },
                    onClick = {
                        expanded = false
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB_SPONSORS_URL)))
                    },
                )
            }
        }
    }
}

@Composable
private fun LicenseDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.license_dialog_close))
            }
        },
        title = { Text(stringResource(R.string.license_dialog_title)) },
        text = {
            Box(modifier = Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState())) {
                Text(stringResource(R.string.license_text))
            }
        },
    )
}

/** Floating card centered over the screen, holding the end-of-game [Podium]. */
@Composable
private fun PodiumCard(players: List<PlayerState>) {
    Box(
        modifier = Modifier
            .padding(32.dp)
            .shadow(elevation = 12.dp, shape = RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(24.dp),
    ) {
        Podium(players = players)
    }
}

/**
 * Top-3 standings by final total, shown once the game is over and there are at least 3 players.
 * Classic podium order left-to-right: 2nd, 1st, 3rd.
 */
@Composable
private fun Podium(players: List<PlayerState>) {
    val top3 = players.sortedByDescending { it.total }.take(3)
    val medalColors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
    )
    val stepHeights = listOf(84.dp, 64.dp, 52.dp)
    val displayOrder = listOf(1, 0, 2).filter { it < top3.size }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Bottom,
    ) {
        displayOrder.forEach { rankIndex ->
            PodiumStep(
                rank = rankIndex + 1,
                name = top3[rankIndex].name,
                score = top3[rankIndex].total,
                color = medalColors[rankIndex],
                height = stepHeights[rankIndex],
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun PodiumStep(rank: Int, name: String, score: Int, color: Color, height: Dp, modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                .background(color),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "$rank",
                style = MaterialTheme.typography.headlineMedium,
                color = Ink,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "$score " + stringResource(R.string.points_suffix),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun RoundsPlayedIndicator(count: Int) {
    Column(
        horizontalAlignment = Alignment.End,
        modifier = Modifier.padding(start = 16.dp),
    ) {
        Text(
            text = stringResource(R.string.rounds_played_label),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = "$count",
            fontSize = 32.sp,
            fontWeight = FontWeight.Black,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(top = 4.dp, bottom = 6.dp),
        )
    }
}

@Composable
private fun TargetScoreField(viewModel: GameViewModel, locked: Boolean, modifier: Modifier = Modifier) {
    val accentColor = MaterialTheme.colorScheme.primary
    val dividerColor = MaterialTheme.colorScheme.outlineVariant
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.target_score_label),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Box(
            modifier = Modifier
                .padding(top = 4.dp)
                .drawBehind {
                    drawLine(
                        color = dividerColor,
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = 2.dp.toPx(),
                    )
                },
        ) {
            BasicTextField(
                value = viewModel.targetScoreInput,
                onValueChange = { viewModel.targetScoreInput = it.filter { c -> c.isDigit() }.take(4) },
                readOnly = locked,
                singleLine = true,
                textStyle = TextStyle(
                    color = accentColor,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                ),
                cursorBrush = SolidColor(accentColor),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp),
            )
        }
    }
}

@Composable
private fun AddPlayerButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(CardTeal),
            contentAlignment = Alignment.Center,
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = Ink)
        }
        Text(
            text = stringResource(R.string.add_player),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(start = 14.dp),
        )
    }
}

/** Commits every player's pending round input at once (see [GameViewModel.endRound]). */
@Composable
private fun EndRoundButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .height(40.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(CardOrange)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.end_round),
            style = MaterialTheme.typography.labelLarge,
            color = Ink,
        )
    }
}

@Composable
private fun NewGameButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(26.dp))
            .background(CardYellow)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.new_game),
            style = MaterialTheme.typography.labelLarge,
            color = Ink,
            fontSize = 16.sp,
        )
    }
}
