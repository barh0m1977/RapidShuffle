package com.ibrahim.game.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ibrahim.game.ui.theme.IndexerTheme

@Composable
fun MainScreen(
    proximityValue: MutableState<Float>,
    currentQuestionIndex: MutableState<Int>,
    zValue: MutableState<Float>,
    navController: NavHostController
) {
    val list = rememberSaveable { mutableStateOf(arrayListOf<String>()) }

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
                HomeScreen(navController, list.value) { newItem ->
                    list.value.add(newItem)
                }

        }
        composable("game") {

                GameScreen(
                    navController = navController,
                    arrayList = list.value,
                    proximityValue = proximityValue,
                    questionIndex = currentQuestionIndex,
                    zValue = zValue // Pass zValue to GameScreen
                )
            }

    }
}