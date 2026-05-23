package com.ibrahim.game.presentation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ibrahim.game.R
import com.ibrahim.game.core.utils.capitalizeFirstOnly
import com.ibrahim.game.presentation.component.GameButton
import com.ibrahim.game.presentation.component.GameTextField
import com.ibrahim.game.ui.theme.GameTheme

@Composable
fun HomeScreen(
    navController: NavController,
    list: ArrayList<String>,
    onAddQuestion: (String) -> Unit
) {
    var textQuestion by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().background(GameTheme.color.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            GameTextField(
                value = textQuestion,
                onValueChange = { textQuestion = it },
                hint = "Question",
                modifier = Modifier.weight(2f)
            )
            GameButton(
                text = "Add",
                onClick = {
                    if (textQuestion.isNotEmpty()) {
                        onAddQuestion(textQuestion.capitalizeFirstOnly())
                        textQuestion = ""
                    } else {
                        Toast.makeText(
                            context,
                            "pls check textField is no question  ",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.padding(20.dp))
        Text(
            text = buildAnnotatedString {
                withStyle(
                    SpanStyle(
                        color = GameTheme.color.secondary.copy(alpha = 0.5f),
                        fontFamily = FontFamily(Font(R.font.tanker_regular)),
                        fontWeight = FontWeight.Normal
                    )
                ) {
                    append("Number of questions: ".capitalizeFirstOnly())
                }

                withStyle(
                    SpanStyle(
                        color = GameTheme.color.secondary,
                        fontFamily = FontFamily(Font(R.font.tanker_regular)),
                        fontWeight = FontWeight.Bold
                    )
                ) {
                    append("${list.size}".capitalizeFirstOnly())
                }
            },
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.padding(20.dp))
        GameButton(
            text = "Play",
            {
                if (list.size >= 2) {
                    navController.navigate("game")
                } else {
                    Toast.makeText(
                        context,
                        "at least should be two or above it to start Game ",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }, modifier = Modifier
        )
    }
}

