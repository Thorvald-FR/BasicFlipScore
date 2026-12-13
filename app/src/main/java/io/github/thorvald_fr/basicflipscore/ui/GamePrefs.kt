package io.github.thorvald_fr.basicflipscore.ui

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.gamePrefsDataStore by preferencesDataStore(name = "flip7_prefs")

private object PrefsKeys {
    /** Player names, in order, joined by "\n" (names come from a single-line field, so they
     *  never contain this separator). */
    val PLAYER_NAMES = stringPreferencesKey("player_names")
    val TARGET_SCORE = intPreferencesKey("target_score")
}

data class SavedGameSetup(val playerNames: List<String>, val targetScore: Int)

/** Persists only the players list and the target score — not round-by-round history. */
class GamePrefsStore(private val context: Context) {

    suspend fun load(): SavedGameSetup? {
        val prefs = context.gamePrefsDataStore.data.first()
        val namesRaw = prefs[PrefsKeys.PLAYER_NAMES] ?: return null
        val names = namesRaw.split("\n").filter { it.isNotEmpty() }
        if (names.isEmpty()) return null
        val target = prefs[PrefsKeys.TARGET_SCORE] ?: 200
        return SavedGameSetup(names, target)
    }

    suspend fun save(playerNames: List<String>, targetScore: Int) {
        context.gamePrefsDataStore.edit { prefs ->
            prefs[PrefsKeys.PLAYER_NAMES] = playerNames.joinToString("\n")
            prefs[PrefsKeys.TARGET_SCORE] = targetScore
        }
    }
}
