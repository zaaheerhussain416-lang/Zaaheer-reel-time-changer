
package com.example.reeltimechecker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ReelTimeApp()
        }
    }
}

@Composable
fun ReelTimeApp() {
    var instagram by remember { mutableIntStateOf(0) }
    var youtube by remember { mutableIntStateOf(0) }
    var facebook by remember { mutableIntStateOf(0) }

    val total = instagram + youtube + facebook
    val limit = 30
    val progress = (total / limit.toFloat()).coerceIn(0f, 1f)

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFF3F4F6)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    "Reel Time Checker",
                    style = MaterialTheme.typography.headlineMedium
                )

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF172554)
                    )
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            "Today's Screen Time",
                            color = Color.White
                        )
                        Text(
                            "$total / 30 Minutes",
                            color = Color.White,
                            style = MaterialTheme.typography.headlineLarge
                        )
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text(
                            if (total >= limit)
                                "Daily limit reached!"
                            else
                                "You are within your daily limit.",
                            color = Color.White
                        )
                    }
                }

                Text("Tracked Applications",
                    style = MaterialTheme.typography.titleLarge)

                AppCounter("Instagram", instagram) {
                    instagram = it
                }

                AppCounter("YouTube", youtube) {
                    youtube = it
                }

                AppCounter("Facebook", facebook) {
                    facebook = it
                }

                Text(
                    "Note: Demo counters only. Real app usage tracking will be added next.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun AppCounter(
    name: String,
    minutes: Int,
    onChange: (Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(name, style = MaterialTheme.typography.titleMedium)
                Text("$minutes minutes")
            }

            Button(onClick = { onChange(minutes + 5) }) {
                Text("+5 min")
            }
        }
    }
}
