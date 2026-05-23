package com.ibrahim.game.ui.theme


import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import com.ibrahim.game.ui.semanticToken.ColorScheme



object GameTheme{
    val color : ColorScheme
        @Composable @ReadOnlyComposable get() = LocalColor.current
}