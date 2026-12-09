package com.seven.crown

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.seven.crown.ui.CrownApp
import com.seven.crown.ui.theme.SevenSCrownTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SevenSCrownTheme {
                CrownApp()
            }
        }
    }
}
