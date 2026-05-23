package com.ibrahim.game.presentation.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.ibrahim.game.core.utils.capitalizeFirstOnly
import com.ibrahim.game.ui.theme.neonTextStyle

@Composable
fun NeonText(
    text: String,
    color: Color,
    glow: Color
) {
    Text(
        text = text.capitalizeFirstOnly(),
        style = neonTextStyle(color, glow)
    )
}