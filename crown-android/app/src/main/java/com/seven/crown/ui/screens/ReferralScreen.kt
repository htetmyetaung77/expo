package com.seven.crown.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.seven.crown.data.CrownLinks
import com.seven.crown.ui.components.CrownCard
import com.seven.crown.ui.theme.BrightGold
import com.seven.crown.util.copyText
import com.seven.crown.util.shareText

private val guideSteps = listOf(
    "Copy or share your link with new players.",
    "Players who register with your code are linked to your referral.",
    "Check the Telegram channel and bot for the current commission terms.",
    "Use the calculator on the FAQ and Calc tab to estimate your earnings.",
)

@Composable
fun ReferralScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val inviteMessage =
        "Join SEVEN S CROWN with my referral code ${CrownLinks.REFERRAL_CODE}: ${CrownLinks.REGISTER_URL}"

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            CrownCard {
                Text(
                    text = "YOUR REFERRAL CODE",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = CrownLinks.REFERRAL_CODE,
                    style = MaterialTheme.typography.displaySmall,
                    color = BrightGold,
                )
                Text(
                    text = CrownLinks.REGISTER_URL,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Button(
                    onClick = { context.copyText("Referral link", CrownLinks.REGISTER_URL) },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Copy referral link")
                }
                OutlinedButton(
                    onClick = { context.shareText(inviteMessage) },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Share referral link")
                }
            }
        }
        item {
            CrownCard {
                Text("Send to a friend", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = { context.shareText(inviteMessage, CrownLinks.WHATSAPP_PACKAGE) },
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("WhatsApp")
                    }
                    OutlinedButton(
                        onClick = { context.shareText(inviteMessage, CrownLinks.TELEGRAM_PACKAGE) },
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("Telegram")
                    }
                }
            }
        }
        item {
            CrownCard {
                Text("Earnings guide", style = MaterialTheme.typography.titleMedium)
                guideSteps.forEachIndexed { index, step ->
                    Text(
                        text = "${index + 1}. $step",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
