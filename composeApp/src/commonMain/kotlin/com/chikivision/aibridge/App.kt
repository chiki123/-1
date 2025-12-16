package com.chikivision.aibridge

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.chikivision.aibridge.presentation.screen.ProfileScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        // استدعاء الشاشة الرئيسية (الواجب)
        ProfileScreen()
    }
}