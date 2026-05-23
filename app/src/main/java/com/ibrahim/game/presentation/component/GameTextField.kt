package com.ibrahim.game.presentation.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ibrahim.game.R
import com.ibrahim.game.core.utils.capitalizeFirstOnly

@Composable
fun GameTextField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String = "Question",
    modifier: Modifier
) {
    val corner = 18.dp

    Box(
        modifier = modifier
            .height(56.dp)
            .fillMaxWidth()
    ) {

        // Background + border using Canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
            val r = corner.toPx()

            // Background gradient
            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF3C4),
                        Color(0xFFFFE082)
                    )
                ),
                cornerRadius = CornerRadius(r, r),
                size = size
            )

            // Border
            drawRoundRect(
                color = Color(0xFF5A3E1B),
                cornerRadius = CornerRadius(r, r),
                style = Stroke(width = 3f)
            )
        }

        // Actual input
        androidx.compose.material3.TextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = {
                Text(
                    text = hint,
                    color = Color(0xFF5A3E1B).copy(alpha = 0.6f),
                    fontFamily = FontFamily(Font(R.font.tanker_regular))
                )
            },
            textStyle = androidx.compose.ui.text.TextStyle(
                color = Color(0xFF3E2A14),
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.tanker_regular)),
                fontWeight = FontWeight.Bold
            ),
            colors = androidx.compose.material3.TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                cursorColor = Color(0xFF3E2A14),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxSize()
        )
    }
}