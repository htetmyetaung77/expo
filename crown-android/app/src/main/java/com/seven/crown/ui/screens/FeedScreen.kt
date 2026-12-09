package com.seven.crown.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.seven.crown.data.ChannelPost
import com.seven.crown.data.CrownLinks
import com.seven.crown.data.FeedSource
import com.seven.crown.domain.CheckInState
import com.seven.crown.ui.FeedUiState
import com.seven.crown.ui.components.CheckInCard
import com.seven.crown.ui.components.CrownActionRow
import com.seven.crown.ui.components.CrownCard
import com.seven.crown.ui.components.HeroHeader
import com.seven.crown.util.copyText
import com.seven.crown.util.openUrl
import com.seven.crown.util.shareText
import java.time.LocalDate

@Composable
fun FeedScreen(
    feed: FeedUiState,
    checkIn: CheckInState,
    today: LocalDate,
    onRefresh: () -> Unit,
    onCheckIn: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { HeroHeader() }
        item {
            CrownActionRow(
                onOpenBot = { context.openUrl(CrownLinks.BOT_URL) },
                onRegister = { context.openUrl(CrownLinks.REGISTER_URL) },
            )
        }
        item {
            CheckInCard(state = checkIn, today = today, onCheckIn = onCheckIn)
        }
        item {
            FeedHeader(feed = feed, onRefresh = onRefresh)
        }
        if (feed.errorMessage != null) {
            item {
                Text(
                    text = feed.errorMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
        }
        items(feed.posts, key = { post -> "${post.id}-${post.text.hashCode()}" }) { post ->
            ChannelPostCard(
                post = post,
                onOpen = { context.openUrl(post.url) },
                onCopy = { context.copyText("Channel post", post.text) },
                onShare = { context.shareText(post.text) },
            )
        }
    }
}

@Composable
private fun FeedHeader(feed: FeedUiState, onRefresh: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column {
                Text("Latest Updates", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = sourceLabel(feed.source),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            IconButton(onClick = onRefresh, enabled = !feed.isRefreshing) {
                Icon(Icons.Default.Refresh, contentDescription = "Refresh updates")
            }
        }
        if (feed.isRefreshing) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun ChannelPostCard(
    post: ChannelPost,
    onOpen: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
) {
    CrownCard {
        Text(post.text, style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = onOpen) { Text("Open") }
            TextButton(onClick = onCopy) { Text("Copy") }
            TextButton(onClick = onShare) { Text("Share") }
        }
    }
}

private fun sourceLabel(source: FeedSource): String = when (source) {
    FeedSource.LIVE -> "Live from the Telegram channel"
    FeedSource.SAVED -> "Saved updates (offline copy)"
    FeedSource.SAMPLE -> "Sample updates. Refresh to load live posts."
}
