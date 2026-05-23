package com.ibrahim.game.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.ibrahim.game.ui.semanticToken.ColorScheme
import com.ibrahim.game.ui.semanticToken.defaultDarkColors
import com.ibrahim.game.ui.semanticToken.defaultLightColor


@Composable
fun IndexerTheme(
    content: @Composable () -> Unit
) {

    val colorScheme = if (isSystemInDarkTheme()) {
        defaultDarkColors
    } else {
        defaultLightColor
    }

    CompositionLocalProvider(
        LocalColor provides colorScheme
    ) {
        content()
    }
}