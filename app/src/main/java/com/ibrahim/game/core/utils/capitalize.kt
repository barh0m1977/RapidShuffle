package com.ibrahim.game.core.utils

fun String.capitalizeFirstOnly(): String {
    return this.lowercase().replaceFirstChar {
        if (it.isLowerCase()) it.titlecase() else it.toString()
    }
}