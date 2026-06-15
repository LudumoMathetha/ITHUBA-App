package com.example.ithuba.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp
import com.example.ithuba.BudgetViewModel
import com.example.ithuba.data.CategoryTotal
import com.example.ithuba.data.Goal

/**
 * ReportsScreen - This shows the spending graph and the goals comparison.
 * As a student, I decided to draw the graph myself using Canvas to save time!
 */
@Composable
fun ReportsScreen(viewModel: BudgetViewModel) {
    var startDate by remember { mutableStateOf("2024-10-01") }
    var endDate by remember { mutableStateOf("2024-10-31") }
    
    val categoryTotals by viewModel.getCategoryTotals(startDate, endDate).observeAsState(emptyList())
    
    // We need to fetch the goal for the month. Hardcoding October for now.
    var goal by remember { mutableStateOf<Goal?>(null) }
    
    LaunchedEffect(startDate) {
        val month = startDate.substring(0, 7) // e.g. "2024-10"
        goal = viewModel.getGoal(month)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Text("Spending Visual Report", style = MaterialTheme.typography.headlineSmall)
            
            Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = startDate,
                    onValueChange = { startDate = it },
                    label = { Text("From") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("To") },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Text("Category Spending Graph", style = MaterialTheme.typography.titleMedium)
            Text("Min/Max Goals are shown as lines", style = MaterialTheme.typography.labelSmall)
            
            // Student note: Drawing a simple bar chart
            Card(
                modifier = Modifier.fillMaxWidth().height(300.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                SpendingGraph(categoryTotals, goal)
            }
        }

        item {
            Text("Goal Performance", style = MaterialTheme.typography.titleMedium)
            GoalVisualIndicator(categoryTotals, goal)
        }
    }
}

/**
 * SpendingGraph - A custom bar chart drawn using Canvas.
 * It shows bars for each category and lines for min/max goals.
 */
@Composable
fun SpendingGraph(data: List<CategoryTotal>, goal: Goal?) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val maxSpent = (data.maxByOrNull { it.totalAmount }?.totalAmount ?: 100.0).coerceAtLeast(goal?.maxGoal ?: 0.0)

    Canvas(modifier = Modifier.fillMaxSize().padding(32.dp)) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        val barWidth = if (data.isNotEmpty()) (canvasWidth / data.size) * 0.7f else 100f
        val space = if (data.isNotEmpty()) (canvasWidth / data.size) * 0.3f else 20f

        // Draw Bars
        data.forEachIndexed { index, item ->
            val barHeight = (item.totalAmount / maxSpent).toFloat() * canvasHeight
            val x = index * (barWidth + space)
            
            drawRect(
                color = primaryColor,
                topLeft = Offset(x, canvasHeight - barHeight),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
            )
            
            // Draw category names (simple text via native canvas)
            drawContext.canvas.nativeCanvas.drawText(
                item.categoryName.take(5),
                x,
                canvasHeight + 20f,
                android.graphics.Paint().apply {
                    color = android.graphics.Color.GRAY
                    textSize = 30f
                }
            )
        }

        // Draw Goal Lines if they exist
        goal?.let {
            val minPos = canvasHeight - (it.minGoal / maxSpent).toFloat() * canvasHeight
            val maxPos = canvasHeight - (it.maxGoal / maxSpent).toFloat() * canvasHeight

            // Min Goal Line (Yellow-ish)
            drawLine(
                color = Color(0xFFFBC02D),
                start = Offset(0f, minPos),
                end = Offset(canvasWidth, minPos),
                strokeWidth = 4f
            )

            // Max Goal Line (Red-ish)
            drawLine(
                color = Color.Red,
                start = Offset(0f, maxPos),
                end = Offset(canvasWidth, maxPos),
                strokeWidth = 4f
            )
        }
    }
}

/**
 * GoalVisualIndicator - Shows a progress bar indicating where the user stands.
 */
@Composable
fun GoalVisualIndicator(data: List<CategoryTotal>, goal: Goal?) {
    if (goal == null) {
        Text("Set a goal in the dashboard first!")
        return
    }

    val totalSpent = data.sumOf { it.totalAmount }
    val progress = (totalSpent / goal.maxGoal).toFloat().coerceIn(0f, 1.2f)
    
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Total Spent: R$totalSpent")
        LinearProgressIndicator(
            progress = { if (progress > 1f) 1f else progress },
            modifier = Modifier.fillMaxWidth().height(16.dp),
            color = if (totalSpent > goal.maxGoal) Color.Red else if (totalSpent < goal.minGoal) Color.Gray else Color.Green
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Min: R${goal.minGoal}", style = MaterialTheme.typography.labelSmall)
            Text("Max: R${goal.maxGoal}", style = MaterialTheme.typography.labelSmall)
        }
        
        val message = when {
            totalSpent > goal.maxGoal -> "Oops! You've exceeded your maximum goal. 🛑"
            totalSpent < goal.minGoal -> "You're spending less than your minimum goal! 📉"
            else -> "Perfect! You're right in the sweet spot. 🎯"
        }
        Text(message, modifier = Modifier.padding(top = 8.dp), style = MaterialTheme.typography.bodyMedium)
    }
}
