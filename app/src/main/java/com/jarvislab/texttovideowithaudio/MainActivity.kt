package com.jarvislab.texttovideowithaudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF00E5FF),
                    onPrimary = Color(0xFF05080F),
                    background = Color(0xFF090E1A),
                    surface = Color(0xFF111A2B)
                )
            ) {
                JarvisBuiltAppScreen()
            }
        }
    }
}

@Composable
fun JarvisBuiltAppScreen() {
    var inputText by remember { mutableStateOf("") }
    var entries by remember { mutableStateOf(listOf<String>()) }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("text to video with audio", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("text to video with audio", style = MaterialTheme.typography.bodyMedium)
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                label = { Text("Enter item or note") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    if (inputText.isNotBlank()) {
                        entries = listOf(inputText.trim()) + entries
                        inputText = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("ADD ENTRY", color = Color(0xFF05080F), fontWeight = FontWeight.ExtraBold)
            }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(entries) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(item, modifier = Modifier.padding(14.dp))
                    }
                }
            }
        }
    }
}