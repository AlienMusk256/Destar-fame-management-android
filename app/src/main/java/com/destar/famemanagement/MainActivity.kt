package com.destar.famemanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DestarGreen = Color(0xFF087A3D)
private val DestarBlack = Color(0xFF101713)
private val DestarBackground = Color(0xFFF4F7F4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DestarApp()
        }
    }
}

@Composable
fun DestarApp() {
    var selected by remember { mutableStateOf("Home") }

    MaterialTheme {
        Scaffold(
            containerColor = DestarBackground,
            bottomBar = {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    listOf(
                        "Home",
                        "Learn",
                        "Community",
                        "Profile"
                    ).forEach { page ->
                        NavigationBarItem(
                            selected = selected == page,
                            onClick = { selected = page },
                            icon = {
                                Text(page.take(1))
                            },
                            label = {
                                Text(page)
                            }
                        )
                    }
                }
            }
        ) { padding ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                DestarGreen,
                                RoundedCornerShape(20.dp)
                            )
                            .padding(22.dp)
                    ) {
                        Text(
                            text = "DESTAR FAME",
                            color = Color.White,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "MANAGEMENT",
                            color = Color.White,
                            fontSize = 19.sp
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = "CONNECT • LEARN • CREATE • GROW",
                            color = Color.White
                        )
                    }
                }

                item {
                    Text(
                        text = "Welcome to DESTAR",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = DestarBlack
                    )

                    Text(
                        text = "Your platform for education, technology and community.",
                        color = Color.DarkGray
                    )
                }

                item {
                    Text(
                        text = selected,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = DestarGreen
                    )
                }

                val sections = when (selected) {

                    "Home" -> listOf(
                        "Education" to "Explore learning opportunities worldwide.",
                        "Community" to "Connect with fellow students.",
                        "Entertainment" to "Discover creative content.",
                        "DESTAR HOPE FOUNDATION" to "Supporting students in need.",
                        "Founder" to "Kanyerezi Buyinza Derrick."
                    )

                    "Learn" -> listOf(
                        "Primary Education" to "Foundational learning resources.",
                        "Secondary Education" to "Notes, revision and exam preparation.",
                        "University" to "Courses and university information.",
                        "Technology" to "Learn coding and web development."
                    )

                    "Community" -> listOf(
                        "Student Network" to "Connect with other learners.",
                        "Messaging" to "Communication feature coming soon.",
                        "Creative Posts" to "Share your ideas and talents."
                    )

                    else -> listOf(
                        "My Profile" to "Your personal account.",
                        "Registration" to "Account creation coming soon.",
                        "My Biography" to "Discover the founder's story.",
                        "Settings" to "Application preferences."
                    )
                }

                items(sections) { section ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text(
                                text = section.first,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = DestarGreen
                            )

                            Spacer(
                                modifier = Modifier.height(7.dp)
                            )

                            Text(
                                text = section.second,
                                color = DestarBlack
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "DESTAR FAME MANAGEMENT © 2026",
                        color = DestarGreen,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
