package com.seven.crown.data

import java.net.HttpURLConnection
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ChannelFeedRepository {

    suspend fun fetchLatest(limit: Int = DEFAULT_LIMIT): Result<List<ChannelPost>> =
        withContext(Dispatchers.IO) {
            runCatching {
                val html = download(CrownLinks.CHANNEL_FEED_URL)
                parseChannelPreview(html).takeLast(limit).reversed()
            }
        }

    private fun download(address: String): String {
        val connection = URL(address).openConnection() as HttpURLConnection
        try {
            connection.connectTimeout = TIMEOUT_MS
            connection.readTimeout = TIMEOUT_MS
            connection.setRequestProperty("User-Agent", USER_AGENT)
            check(connection.responseCode in 200..299) {
                "Channel responded with HTTP ${connection.responseCode}"
            }
            return connection.inputStream.bufferedReader().use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }

    companion object {
        private const val DEFAULT_LIMIT = 20
        private const val TIMEOUT_MS = 10_000
        private const val USER_AGENT = "Mozilla/5.0 (Linux; Android 14) SevenSCrown/1.0"
        private const val MESSAGE_MARKER = "tgme_widget_message_wrap"

        private val postIdPattern = Regex("data-post=\"[^\"/]+/(\\d+)\"")
        private val messageTextPattern = Regex(
            """<div class="tgme_widget_message_text[^"]*"[^>]*>([\s\S]*?)</div>""",
        )
        private val lineBreakPattern = Regex("<br\\s*/?>")
        private val tagPattern = Regex("<[^>]+>")

        /**
         * Telegram's public preview page lists each message in its own wrapper block,
         * oldest first. Each block is parsed on its own so a media-only post can't
         * pick up text from the next post.
         */
        internal fun parseChannelPreview(html: String): List<ChannelPost> =
            html.split(MESSAGE_MARKER)
                .drop(1)
                .mapNotNull { block ->
                    val id = postIdPattern.find(block)?.groupValues?.get(1)?.toLongOrNull()
                        ?: return@mapNotNull null
                    val rawText = messageTextPattern.find(block)?.groupValues?.get(1)
                        ?: return@mapNotNull null
                    val text = htmlFragmentToText(rawText)
                    if (text.isBlank()) null else ChannelPost(id = id, text = text)
                }

        private fun htmlFragmentToText(fragment: String): String =
            fragment
                .replace(lineBreakPattern, "\n")
                .replace(tagPattern, "")
                .replace("&nbsp;", " ")
                .replace("&quot;", "\"")
                .replace("&#39;", "'")
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replace("&amp;", "&")
                .trim()
    }
}
