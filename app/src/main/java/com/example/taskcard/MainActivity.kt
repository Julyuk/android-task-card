package com.example.taskcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TaskCardScreen()
                }
            }
        }
    }
}

@Composable
fun TaskCardScreen() {
    // State: is the task done?
    var isDone by remember { mutableStateOf(false) }
    // State: how many times the button was pressed
    var count by remember { mutableStateOf(0) }

    val taskTitle = "Вивчити мобільну розробку"
    val priorityText = "Середній"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Title row with priority indicator
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Colored circle indicator: red if not done, green check if done
                    if (isDone) {
                        Text(text = "✅", fontSize = 22.sp)
                    } else {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .background(Color.Red, shape = CircleShape)
                        )
                    }

                    // Task title: gray + strikethrough when done
                    Text(
                        text = taskTitle,
                        style = TextStyle(
                            fontSize = 18.sp,
                            color = if (isDone) Color.Gray else Color.Black,
                            textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None
                        )
                    )
                }

                // Priority badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = "Пріоритет: $priorityText",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = TextStyle(
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    )
                }

                // Toggle button
                Button(
                    onClick = {
                        isDone = !isDone
                        count++
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = if (isDone) "Відмінити" else "Позначити виконаною")
                }

                // Press counter
                Text(
                    text = "Натиснуто разів: $count",
                    style = TextStyle(fontSize = 14.sp, color = Color.Gray)
                )
            }
        }
    }
}
