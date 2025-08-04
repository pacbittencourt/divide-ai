package com.pacbittencourt.divideai.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun LoadingView() {
    Box(
        modifier =
            Modifier.fillMaxSize()
                .clickable(
                    enabled = false,
                    interactionSource = null,
                    indication = null,
                    onClick = {})
                .background(Color(0, 0, 0, 0x55)),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = Color.LightGray)
    }
}
