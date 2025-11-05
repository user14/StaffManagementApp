package com.puji.staffmanagementapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.puji.staffmanagementapp.presentation.navigation.StaffNavHost
import com.puji.staffmanagementapp.presentation.theme.StaffManagementTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main entry point activity that hosts the Compose navigation graph.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StaffManagementTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    StaffNavHost()
                }
            }
        }
    }
}
