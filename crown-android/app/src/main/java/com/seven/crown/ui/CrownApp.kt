package com.seven.crown.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.seven.crown.ui.screens.ChannelWebScreen
import com.seven.crown.ui.screens.FaqCalculatorScreen
import com.seven.crown.ui.screens.FeedScreen
import com.seven.crown.ui.screens.ReferralScreen
import java.time.LocalDate

enum class CrownTab(val label: String, val icon: ImageVector) {
    UPDATES("Updates", Icons.Default.List),
    REFERRALS("Referrals", Icons.Default.Share),
    FAQ("FAQ & Calc", Icons.Default.Info),
    CHANNEL("Channel", Icons.AutoMirrored.Filled.Send),
}

@Composable
fun CrownApp(viewModel: CrownViewModel = viewModel()) {
    var selectedTab by rememberSaveable { mutableStateOf(CrownTab.UPDATES) }
    val saveableStateHolder = rememberSaveableStateHolder()
    val feed by viewModel.feed.collectAsStateWithLifecycle()
    val checkIn by viewModel.checkIn.collectAsStateWithLifecycle()
    val today = LocalDate.now()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                CrownTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = tab == selectedTab,
                        onClick = { selectedTab = tab },
                        icon = { Icon(tab.icon, contentDescription = null) },
                        label = { Text(tab.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            // Keeps each tab's state (calculator inputs, WebView scroll position) while switching tabs.
            saveableStateHolder.SaveableStateProvider(selectedTab) {
                when (selectedTab) {
                    CrownTab.UPDATES -> FeedScreen(
                        feed = feed,
                        checkIn = checkIn,
                        today = today,
                        onRefresh = viewModel::refreshFeed,
                        onCheckIn = viewModel::checkInToday,
                    )
                    CrownTab.REFERRALS -> ReferralScreen()
                    CrownTab.FAQ -> FaqCalculatorScreen()
                    CrownTab.CHANNEL -> ChannelWebScreen()
                }
            }
        }
    }
}
