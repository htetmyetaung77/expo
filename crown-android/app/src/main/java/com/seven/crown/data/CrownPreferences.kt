package com.seven.crown.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.seven.crown.domain.CheckInState
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.crownDataStore by preferencesDataStore(name = "crown_prefs")

data class SavedFeed(
    val posts: List<ChannelPost>,
    val savedAtMillis: Long,
)

class CrownPreferences(private val context: Context) {

    private val dataStore get() = context.crownDataStore

    val checkIn: Flow<CheckInState> = dataStore.data.map { prefs ->
        CheckInState(
            streak = prefs[STREAK] ?: 0,
            lastCheckIn = prefs[LAST_CHECK_IN]?.let { stored ->
                runCatching { LocalDate.parse(stored) }.getOrNull()
            },
        )
    }

    val savedFeed: Flow<SavedFeed?> = dataStore.data.map { prefs ->
        prefs[FEED_JSON]?.let { json ->
            SavedFeed(
                posts = decodePosts(json),
                savedAtMillis = prefs[FEED_SAVED_AT] ?: 0L,
            )
        }
    }

    suspend fun currentCheckIn(): CheckInState = checkIn.first()

    suspend fun saveCheckIn(state: CheckInState) {
        dataStore.edit { prefs ->
            prefs[STREAK] = state.streak
            state.lastCheckIn?.let { prefs[LAST_CHECK_IN] = it.toString() }
        }
    }

    suspend fun saveFeed(posts: List<ChannelPost>, savedAtMillis: Long) {
        dataStore.edit { prefs ->
            prefs[FEED_JSON] = encodePosts(posts)
            prefs[FEED_SAVED_AT] = savedAtMillis
        }
    }

    private companion object {
        val STREAK = intPreferencesKey("check_in_streak")
        val LAST_CHECK_IN = stringPreferencesKey("check_in_last_date")
        val FEED_JSON = stringPreferencesKey("feed_json")
        val FEED_SAVED_AT = longPreferencesKey("feed_saved_at")

        fun encodePosts(posts: List<ChannelPost>): String =
            JSONArray().apply {
                posts.forEach { post ->
                    put(
                        JSONObject()
                            .put("id", post.id ?: 0L)
                            .put("text", post.text),
                    )
                }
            }.toString()

        fun decodePosts(json: String): List<ChannelPost> =
            runCatching {
                val array = JSONArray(json)
                List(array.length()) { index ->
                    val item = array.getJSONObject(index)
                    ChannelPost(
                        id = item.optLong("id").takeIf { it > 0L },
                        text = item.getString("text"),
                    )
                }
            }.getOrDefault(emptyList())
    }
}
