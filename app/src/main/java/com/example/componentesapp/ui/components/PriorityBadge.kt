package com.example.componentesapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


enum class Priority { BAJA, NORMAL, ALTA, CRITICA }

@Composable
fun PriorityBadge(priority: Priority, modifier: Modifier = Modifier) {
    val (bg, fg) = when (priority) {
        Priority.BAJA -> Color(0xFFDFF6E3) to Color(0xFF1B5E20)
        Priority.NORMAL -> Color(0xFFEEF3FF) to Color(0xFF1A237E)
        Priority.ALTA -> Color(0xFFFFF3E0) to Color(0xFFE65100)
        Priority.CRITICA -> Color(0xFFFFEBEE) to Color(0xFFB71C1C)
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(bg, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = priority.name,
            color = fg,
            style = MaterialTheme.typography.labelMedium
        )
    }
}
