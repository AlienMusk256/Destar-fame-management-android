package com.destar.famemanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF087A3D)
private val Black = Color(0xFF101713)
private val Page = Color(0xFFF4F7F4)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContent { DestarApp() }
 }
}

@Composable
fun DestarApp() {
 var selected by remember { mutableStateOf("Home") }
 MaterialTheme(colorScheme = lightColorScheme(primary = Green, background = Page, surface = Color.White)) {
  Scaffold(
   containerColor = Page,
   bottomBar = {
    NavigationBar(containerColor = Color.White) {
     listOf("Home", "Learn", "Community", "Profile").forEach { item ->
      NavigationBarItem(selected == item, onClick = { selected = item }, icon = {}, label = { Text(item) })
     }
    }
   }
  ) { padding ->
   LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
    item {
     Column(Modifier.fillMaxWidth().background(Green, RoundedCornerShape(20.dp)).padding(20.dp)) {
      Text("✦ DESTAR FAME", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
      Text("MANAGEMENT", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
      Spacer(Modifier.height(12.dp))
      Text("CONNECT • LEARN • CREATE • GROW", color = Color(0xFFD8FFE5), fontSize = 12.sp)
     }
    }
    item {
     Text(when(selected) {
      "Home" -> "Welcome to your world."
      "Learn" -> "Education Centre"
      "Community" -> "Student Community"
      else -> "Your Profile"
     }, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Black)
    }
    when(selected) {
     "Home" -> {
      item { FeatureCard("Education", "Explore primary, secondary, university and digital learning resources.") }
      item { FeatureCard("Community", "Connect with learners and share positive, educational ideas.") }
      item { FeatureCard("DESTAR HOPE FOUNDATION", "A project vision to encourage and support learners in Uganda.") }
     }
     "Learn" -> {
      item { FeatureCard("Primary", "Foundational learning resources and study skills.") }
      item { FeatureCard("Secondary", "Subject revision, notes and exam preparation.") }
      item { FeatureCard("University", "Explore courses, admissions and career pathways.") }
      item { FeatureCard("Technology", "Begin learning coding, web design and IT skills.") }
     }
     "Community" -> item { FeatureCard("Coming next", "The community feed, safe posting and messaging will be added in the next development stage.") }
     else -> item { FeatureCard("Founder", "Kanyerezi Buyinza Derrick\n\nVision: to support fellow learners through education, technology, creativity and opportunity.") }
    }
    item { Text("Starter version: online accounts, chat, uploads and live feeds are not connected yet.", color = Color.DarkGray, fontSize = 12.sp) }
   }
  }
 }
}

@Composable
fun FeatureCard(title: String, description: String) {
 Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
  Column(Modifier.padding(18.dp)) {
   Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Green)
   Spacer(Modifier.height(7.dp))
   Text(description, color = Black, lineHeight = 21.sp)
  }
 }
}
