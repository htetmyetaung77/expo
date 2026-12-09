package com.seven.crown.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.seven.crown.data.FaqItem
import com.seven.crown.data.FaqItems
import com.seven.crown.domain.EarningsInput
import com.seven.crown.domain.estimateEarnings
import com.seven.crown.ui.components.CrownCard
import com.seven.crown.ui.theme.BrightGold

@Composable
fun FaqCalculatorScreen(modifier: Modifier = Modifier) {
    var players by rememberSaveable { mutableStateOf("") }
    var averageDeposit by rememberSaveable { mutableStateOf("") }
    var commissionPercent by rememberSaveable { mutableStateOf("") }

    val estimate = estimateEarnings(
        EarningsInput(
            players = players.toIntOrNull() ?: 0,
            averageDeposit = averageDeposit.toDoubleOrNull() ?: 0.0,
            commissionPercent = commissionPercent.toDoubleOrNull() ?: 0.0,
        ),
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            CrownCard {
                Text("Earnings Calculator", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = "Enter your own figures. Use the commission rate from your agent terms.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                CalculatorField(
                    label = "Referred players",
                    value = players,
                    onValueChange = { players = it },
                )
                CalculatorField(
                    label = "Average deposit per player",
                    value = averageDeposit,
                    onValueChange = { averageDeposit = it },
                )
                CalculatorField(
                    label = "Commission rate (%)",
                    value = commissionPercent,
                    onValueChange = { commissionPercent = it },
                )
                HorizontalDivider()
                Text(
                    text = "Estimated earnings",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = "%,.2f".format(estimate),
                    style = MaterialTheme.typography.titleLarge,
                    color = BrightGold,
                )
            }
        }
        item {
            Text("FAQ", style = MaterialTheme.typography.titleLarge)
        }
        items(FaqItems) { faq ->
            FaqCard(faq)
        }
    }
}

@Composable
private fun CalculatorField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = { input -> onValueChange(input.filter { it.isDigit() || it == '.' }) },
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun FaqCard(faq: FaqItem) {
    CrownCard {
        Text(faq.question, style = MaterialTheme.typography.titleMedium)
        Text(
            text = faq.answer,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
