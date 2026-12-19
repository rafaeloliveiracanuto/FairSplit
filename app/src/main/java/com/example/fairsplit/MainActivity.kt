package com.example.fairsplit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.fairsplit.ui.navigation.FairSplitNavHost
import com.example.fairsplit.ui.theme.FairSplitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FairSplitTheme {
                FairSplitNavHost()
            }
        }
    }
}
