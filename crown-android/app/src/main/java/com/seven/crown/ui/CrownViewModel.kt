package com.seven.crown.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.seven.crown.data.ChannelFeedRepository
import com.seven.crown.data.ChannelPost
import com.seven.crown.data.CrownPreferences
import com.seven.crown.data.FeedSource
import com.seven.crown.data.SamplePosts
import com.seven.crown.domain.CheckInState
import com.seven.crown.domain.recordCheckIn
import java.time.LocalDate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FeedUiState(
    val posts: List<ChannelPost> = SamplePosts,
    val source: FeedSource = FeedSource.SAMPLE,
    val isRefreshing: Boolean = false,
    val errorMessage: String? = null,
)

class CrownViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = CrownPreferences(application)
    private val repository = ChannelFeedRepository()

    private val _feed = MutableStateFlow(FeedUiState())
    val feed: StateFlow<FeedUiState> = _feed.asStateFlow()

    val checkIn: StateFlow<CheckInState> = preferences.checkIn.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        CheckInState(),
    )

    init {
        viewModelScope.launch {
            preferences.savedFeed.first()?.let { saved ->
                _feed.update { it.copy(posts = saved.posts, source = FeedSource.SAVED) }
            }
            loadLiveFeed()
        }
    }

    fun refreshFeed() {
        if (_feed.value.isRefreshing) return
        viewModelScope.launch { loadLiveFeed() }
    }

    fun checkInToday() {
        viewModelScope.launch {
            val updated = preferences.checkIn.first().recordCheckIn(LocalDate.now())
            preferences.saveCheckIn(updated)
        }
    }

    private suspend fun loadLiveFeed() {
        _feed.update { it.copy(isRefreshing = true, errorMessage = null) }
        repository.fetchLatest().fold(
            onSuccess = { posts ->
                if (posts.isEmpty()) {
                    showRefreshFailure("The channel page had no readable posts.")
                } else {
                    preferences.saveFeed(posts, System.currentTimeMillis())
                    _feed.update { FeedUiState(posts = posts, source = FeedSource.LIVE) }
                }
            },
            onFailure = {
                showRefreshFailure("Live refresh failed. Showing your last saved updates.")
            },
        )
    }

    private fun showRefreshFailure(message: String) {
        _feed.update { it.copy(isRefreshing = false, errorMessage = message) }
    }
}
