package com.seven.crown.data

data class ChannelPost(
    val id: Long?,
    val text: String,
) {
    val url: String
        get() = id?.let { "${CrownLinks.CHANNEL_URL}/$it" } ?: CrownLinks.CHANNEL_URL
}

enum class FeedSource { LIVE, SAVED, SAMPLE }

val SamplePosts: List<ChannelPost> = listOf(
    ChannelPost(
        id = null,
        text = "Welcome to SEVEN S CROWN. Refresh to load the latest posts from the official Telegram channel.",
    ),
    ChannelPost(
        id = null,
        text = "Open Channel to read the full Telegram feed with media.",
    ),
)
