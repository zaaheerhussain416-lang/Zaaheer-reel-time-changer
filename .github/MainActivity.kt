
package com.example.reeltimechecker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ReelTimeApp()
            }
        }
    }
}

@Composable
fun ReelTimeApp() {

    var instagram by remember { mutableStateOf(0) }
    var youtube by remember { mutableStateOf(0) }
    var facebook by remember { mutableStateOf(0) }

    val total = instagram + youtube + facebook
    val limit = 30
    val remaining = (limit - total).coerceAtLeast(0)
    val progress = (total.toFloat() / limit).coerceIn(0f, 1f)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF1F5F9)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Text(
                "REEL TIME",
                fontSize = 14.sp,
                color = Color(0xFF64748B)
            )

            Text(
                "Stay in Control 👋",
                style = MaterialTheme.typography.headlineMedium,
                color = Color(0xFF172554)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF172554)
                )
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    Text(
                        "TODAY'S SCREEN TIME",
                        color = Color.LightGray
                    )

                    Text(
                        "$total min",
                        color = Color.White,
                        style = MaterialTheme.typography.headlineLarge
                    )

                    LinearProgressIndicator(
                        progress = progress,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(9.dp),
                        color = Color(0xFF22C55E),
                        trackColor = Color(0xFF475569)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Goal: $limit min",
                            color = Color.White
                        )

                        Text(
                            "$remaining min left",
                            color = Color(0xFF86EFAC)
                        )
                    }

                    Text(
                        if (total >= limit)
                            "⚠ Daily goal reached!"
                        else
                            "✨ Keep your screen time healthy!"
                    , color = Color.White)
                }
            }

            Text(
                "Your Applications",
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF172554)
            )

            AppCounter(
                "Instagram",
                instagram,
                Color(0xFFE1306C)
            ) {
                instagram = it
            }

            AppCounter(
                "YouTube",
                youtube,
                Color(0xFFFF0000)
            ) {
                youtube = it
            }

            AppCounter(
                "Facebook",
                facebook,
                Color(0xFF1877F2)
            ) {
                facebook = it
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Usage Summary",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text("Total: $total minutes")
                    Text("Daily goal: $limit minutes")
                    Text("Used: ${(progress * 100).toInt()}%")
                }
            }

            Button(
                onClick = {
                    instagram = 0
                    youtube = 0
                    facebook = 0
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFDC2626)
                )
            ) {
                Text("RESET ALL")
            }

            Text(
                "Take a break. Enjoy real life! ❤️",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = Color.Gray
            )

            Text(
                "Demo counters only. Automatic phone usage tracking is not enabled.",
                fontSize = 11.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun AppCounter(
    name: String,
    minutes: Int,
    appColor: Color,
    onChange: (Int) -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        "$minutes minutes",
                        color = Color.Gray
                    )
                }

                OutlinedButton(
                    onClick = {
                        onChange((minutes - 5).coerceAtLeast(0))
                    }
                ) {
                    Text("-5")
                }

                Spacer(modifier = Modifier.width(5.dp))

                Button(
                    onClick = {
                        onChange(minutes + 5)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = appColor
                    )
                ) {
                    Text("+5")
                }
            }

            LinearProgressIndicator(
                progress = (minutes / 30f).coerceIn(0f, 1f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = appColor
            )
        }
    }
}
