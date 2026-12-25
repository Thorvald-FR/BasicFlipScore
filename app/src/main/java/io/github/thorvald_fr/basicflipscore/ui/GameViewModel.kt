package io.github.thorvald_fr.basicflipscore.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import io.github.thorvald_fr.basicflipscore.R
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch

/** A single round's score, editable in place (e.g. to fix a typo) via its own text state. */
class RoundEntry(initial: Int) {
    var text by mutableStateOf(initial.toString())
    val value: Int get() = text.toIntOrNull() ?: 0
}

/** One player's name, running total and round-by-round history. */
class PlayerState(val id: Int, initialName: String) {
    var name by mutableStateOf(initialName)
    val rounds = mutableStateListOf<RoundEntry>()
    var pendingInput by mutableStateOf("")
    val total: Int get() = rounds.sumOf { it.value }
}

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsStore = GamePrefsStore(application)

    var targetScoreInput by mutableStateOf("200")

    val targetScore: Int
        get() = targetScoreInput.toIntOrNull()?.takeIf { it > 0 } ?: 0

    val players = mutableStateListOf<PlayerState>()

    private var nextId = 1

    init {
        viewModelScope.launch {
            val saved = prefsStore.load()
            if (saved != null) {
                targetScoreInput = saved.targetScore.toString()
                saved.playerNames.forEach { addPlayer(name = it) }
            } else {
                addPlayer()
                addPlayer()
            }
            persistOnChange()
        }
    }

    /** Debounced autosave of the players list and the target score (not the round history). */
    @OptIn(FlowPreview::class)
    private fun persistOnChange() {
        viewModelScope.launch {
            snapshotFlow { players.map { it.name } to targetScoreInput }
                .debounce(400)
                .collect { (names, targetRaw) ->
                    val target = targetRaw.toIntOrNull() ?: return@collect
                    prefsStore.save(names, target)
                }
        }
    }

    val winner: PlayerState?
        get() {
            val target = targetScore
            if (target <= 0) return null
            return players.firstOrNull { it.total >= target }
        }

    val isGameOver: Boolean
        get() = winner != null

    /**
     * Number of rounds completed so far. Derived from the players' round histories (the max,
     * not e.g. the first player's, so it stays correct even if a player joined partway through
     * the game and so has fewer rounds recorded than the others) rather than a separate counter,
     * so it resets for free with [startNewGame] and never drifts from [PlayerState.rounds].
     */
    val roundsPlayed: Int
        get() = players.maxOfOrNull { it.rounds.size } ?: 0

    fun addPlayer(name: String? = null) {
        val id = nextId++
        val playerName = name ?: getApplication<Application>().getString(R.string.player_name_default, id)
        players.add(PlayerState(id, playerName))
    }

    fun removePlayer(player: PlayerState) {
        if (isGameOver) return
        if (players.size <= MIN_PLAYERS) return
        players.remove(player)
    }

    /**
     * Commits every player's pending round input at once, ending the current round. This is the
     * only place a round gets committed — there is no longer a per-player immediate commit — so
     * [winner] is only ever evaluated right after a round ends, never mid-round: all totals
     * update together here before [winner] is next read, which is what lets several players
     * reach the target in the same round without the first one locking the rest out. A player
     * with no pending input gets a 0 for the round instead of being skipped, so every player
     * ends the round with the same number of rounds recorded.
     */
    fun endRound() {
        if (isGameOver) return
        players.forEach { player ->
            val value = player.pendingInput.trim().toIntOrNull() ?: 0
            player.rounds.add(RoundEntry(value))
            player.pendingInput = ""
        }
    }

    fun startNewGame() {
        players.forEach {
            it.rounds.clear()
            it.pendingInput = ""
        }
    }

    companion object {
        const val MIN_PLAYERS = 2
    }
}
