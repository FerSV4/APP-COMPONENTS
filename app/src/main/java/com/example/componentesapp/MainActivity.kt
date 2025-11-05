package com.example.componentesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentesapp.ui.theme.ComponentesAPPTheme
import com.example.componentesapp.ui.components.InfoCard

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponentesAPPTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        InfoCardDemo()
                    }
                }
            }
        }
    }
}

@Composable
fun InfoCardDemo() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "InfoCard",
            style = MaterialTheme.typography.titleLarge
        )

        InfoCard(
            title = "Indicaciones de uso",
            description = "Organiza tus tareas, actualmente tienes 0 tareas registradas."
        )


        InfoCard(
            title = "Recordatorio Importante",
            description = "Recuerda que la cuota 7 venció en el mes de julio.",
            backgroundColor = Color(0xFFFFF3E0),
            iconTint = Color(0xFFE65100)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun InfoCardPreview() {
    ComponentesAPPTheme {
        InfoCardDemo()
    }
}
