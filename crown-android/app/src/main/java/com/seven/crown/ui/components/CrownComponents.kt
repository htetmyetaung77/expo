package com.seven.crown.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.seven.crown.data.CrownLinks
import com.seven.crown.domain.CheckInState
import com.seven.crown.domain.displayStreak
import com.seven.crown.domain.isCheckedIn
import com.seven.crown.ui.theme.BrightGold
import com.seven.crown.ui.theme.GoldBorder
import com.seven.crown.ui.theme.ObsidianRaised
import com.seven.crown.ui.theme.RoyalGold
import com.seven.crown.ui.theme.SurfaceCharcoal
import java.time.LocalDate

@Composable
fun CrownCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceCharcoal,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
        border = BorderStroke(1.dp, GoldBorder),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content,
        )
    }
}

@Composable
fun HeroHeader(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(SurfaceCharcoal, ObsidianRaised)))
            .border(1.dp, RoyalGold, RoundedCornerShape(24.dp))
            .padding(24.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "SEVEN S CROWN",
                style = MaterialTheme.typography.displaySmall,
                color = BrightGold,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "VIP Invite & Player Portal",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Referral code ${CrownLinks.REFERRAL_CODE}",
                style = MaterialTheme.typography.labelLarge,
                color = BrightGold,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(RoyalGold.copy(alpha = 0.15f))
                    .padding(horizontal = 14.dp, vertical = 6.dp),
            )
        }
    }
}

@Composable
fun CrownActionRow(
    onOpenBot: () -> Unit,
    onRegister: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Button(
            onClick = onOpenBot,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 52.dp),
        ) {
            Text("Telegram Bot", style = MaterialTheme.typography.labelLarge)
        }
        OutlinedButton(
            onClick = onRegister,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 52.dp),
        ) {
            Text("VIP Registration", style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun CheckInCard(
    state: CheckInState,
    today: LocalDate,
    onCheckIn: () -> Unit,
) {
    val checkedIn = state.isCheckedIn(today)
    CrownCard {
        Text("Daily Check-in", style = MaterialTheme.typography.titleLarge)
        Text(
            text = "Current streak: ${state.displayStreak(today)} day(s)",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Button(
            onClick = onCheckIn,
            enabled = !checkedIn,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(if (checkedIn) "Checked in today" else "Check in today")
        }
    }
}
