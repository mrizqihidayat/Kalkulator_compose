package com.example.kalkulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorUI()
        }
    }
}

@Composable
fun CalculatorUI() {
    var solution by remember { mutableStateOf("0") }
    var result by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.weight(1f))
        // Bagian atas: teks solution & result
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(
                text = solution,
                fontSize = 32.sp,
                color = Color.White,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = result,
                fontSize = 64.sp,
                color = Color.White,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Bagian tombol
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF5B5B5B))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorRow(listOf("C", "(", ")", "/"), solution, result, onUpdate = {
                solution = it.first
                result = it.second
            })
            CalculatorRow(listOf("7", "8", "9", "*"), solution, result, onUpdate = {
                solution = it.first
                result = it.second
            })
            CalculatorRow(listOf("4", "5", "6", "+"), solution, result, onUpdate = {
                solution = it.first
                result = it.second
            })
            CalculatorRow(listOf("1", "2", "3", "-"), solution, result, onUpdate = {
                solution = it.first
                result = it.second
            })
            CalculatorRow(listOf("AC", "0", ".", "="), solution, result, onUpdate = {
                solution = it.first
                result = it.second
            })
        }
    }
}

@Composable
fun CalculatorRow(
    buttons: List<String>,
    solution: String,
    result: String,
    onUpdate: (Pair<String, String>) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        buttons.forEach { label ->
            val bgColor = when (label) {
                "AC" -> Color(0xFFD30000)
                "=" -> Color(0xFFFF9800)
                else -> Color(0xFF1E1E1E)
            }
            val textColor = when (label) {
                "/", "*", "+", "-", "(", ")", "C" -> Color(0xFFFF9800)
                "=" -> Color.White
                else -> Color.White
            }

            Button(
                onClick = {
                    // Contoh update sederhana
                    if (label == "AC") {
                        onUpdate("0" to "0")
                    } else {
                        onUpdate(solution + label to result)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = bgColor),
                shape = CircleShape,
                modifier = Modifier.size(72.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = label,
                    fontSize = if (label == "AC") 20.sp else 32.sp,
                    color = textColor
                )
            }
        }
    }
}
