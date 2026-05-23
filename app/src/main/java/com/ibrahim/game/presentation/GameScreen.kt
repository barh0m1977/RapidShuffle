package com.ibrahim.game.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ibrahim.game.presentation.component.GlowingQuestionCard
import com.ibrahim.game.ui.theme.GameTheme
import kotlinx.coroutines.delay

@Composable
fun GameScreen(
    navController: NavController,
    arrayList: ArrayList<String>,
    proximityValue: MutableState<Float>,
    questionIndex: MutableState<Int>,
    zValue: MutableState<Float>
) {
    LaunchedEffect(proximityValue.value) {
        while (proximityValue.value > 0f) {
            if (questionIndex.value < arrayList.size - 1) {
                questionIndex.value += 1
            } else {
                questionIndex.value = 0
            }
            delay(50)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(GameTheme.color.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (arrayList.isNotEmpty()) {

            GlowingQuestionCard(
                question = arrayList[questionIndex.value],
                numberQ = questionIndex.value + 1
            )
            Text(text = "Proximity: ${proximityValue.value}")
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Z Value Of Accelerometer: ${zValue.value.toInt()}")
            if (zValue.value <= -9f) {
                navController.navigate("home") {
                    popUpTo("game") { inclusive = true }
                }
            }
        } else {
            Text("No questions added")
        }
    }
}