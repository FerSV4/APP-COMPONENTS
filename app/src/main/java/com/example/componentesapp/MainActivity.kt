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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentesapp.ui.theme.ComponentesAPPTheme
import com.example.componentesapp.ui.components.PriorityBadge
import com.example.componentesapp.ui.components.Priority

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponentesAPPTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        PriorityBadgeDemo()
                    }
                }
            }
        }
    }
}

@Composable
fun PriorityBadgeDemo() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Componente PriorityBadge",
            style = MaterialTheme.typography.titleLarge
        )

        PriorityBadge(priority = Priority.BAJA)
        PriorityBadge(priority = Priority.NORMAL)
        PriorityBadge(priority = Priority.ALTA)
        PriorityBadge(priority = Priority.CRITICA)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPriorityBadge() {
    ComponentesAPPTheme {
        PriorityBadgeDemo()
    }
}
