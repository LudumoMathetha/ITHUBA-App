package com.example.ithuba.ui.screens

import android.widget.SeekBar
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.ithuba.BudgetViewModel
import java.text.NumberFormat
import java.util.Locale

/**
 * DashboardScreen - The home screen showing goals and categories.
 * I included a SeekBar and NumberFormat as requested by the assignment.
 */
@Composable
fun DashboardScreen(viewModel: BudgetViewModel) {
    var categoryName by remember { mutableStateOf("") }
    val categories by viewModel.allCategories.observeAsState(emptyList())
    // For gamification, let's observe some expenses
    val expenses by viewModel.getExpenses("2024-01-01", "2024-12-31").observeAsState(emptyList())
    
    // Goals state - student note: "Keeping track of spending limits"
    var minGoal by remember { mutableDoubleStateOf(100.0) }
    var maxGoal by remember { mutableDoubleStateOf(1000.0) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("ITHUBA Dashboard", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            
            // Using NumberFormat for currency formatting
            val currencyFormatter = NumberFormat.getCurrencyInstance(Locale.getDefault())
            Text("Min Spending Goal: ${currencyFormatter.format(minGoal)}")
            Text("Max Spending Goal: ${currencyFormatter.format(maxGoal)}")
        }

        /**
         * Using AndroidView to show a legacy SeekBar in Compose.
         * The assignment asked for a SeekBar, so I'm wrapping it here.
         */
        item {
            Text("Adjust Max Goal Limit:")
            AndroidView(
                factory = { context ->
                    SeekBar(context).apply {
                        max = 10000 // Max limit is R10,000
                        progress = maxGoal.toInt()
                        setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                            override fun onProgressChanged(sb: SeekBar?, p: Int, fromUser: Boolean) {
                                if (fromUser) maxGoal = p.toDouble()
                            }
                            override fun onStartTrackingTouch(sb: SeekBar?) {}
                            override fun onStopTrackingTouch(sb: SeekBar?) {
                                // Save the updated goal to the DB
                                viewModel.setGoal("2024-10", minGoal, maxGoal)
                            }
                        })
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Section to add a new category
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Create New Category", style = MaterialTheme.typography.titleMedium)
                    // EditText equivalent in Compose
                    OutlinedTextField(
                        value = categoryName,
                        onValueChange = { categoryName = it },
                        label = { Text("Category Name (e.g. Travel)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (categoryName.isNotEmpty()) {
                                viewModel.addCategory(categoryName)
                                categoryName = ""
                            }
                        },
                        modifier = Modifier.align(Alignment.End).padding(top = 8.dp)
                    ) {
                        Text("Add Category")
                    }
                }
            }
        }

        item {
            Text("Available Categories:", style = MaterialTheme.typography.titleMedium)
        }

        // Displaying categories from the database
        items(categories) { category ->
            Text("- ${category.name}", modifier = Modifier.padding(start = 8.dp))
        }

        item {
            Text("Your Achievements 🏆", style = MaterialTheme.typography.titleMedium)
            AchievementSection(expenses)
        }
    }
}

/**
 * AchievementSection - Gamification logic!
 * I'm checking the data to see if the user deserves a badge.
 */
@Composable
fun AchievementSection(expenses: List<com.example.ithuba.data.Expense>) {
    Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        // Badge 1: Getting Started
        BadgeItem(
            name = "Newbie",
            icon = "🌱",
            isUnlocked = expenses.isNotEmpty(),
            desc = "Logged your first expense!"
        )
        
        // Badge 2: Consistent Logger
        BadgeItem(
            name = "Tracker",
            icon = "📈",
            isUnlocked = expenses.size >= 5,
            desc = "Logged 5+ expenses!"
        )

        // Badge 3: Big Spender or Budget Saver?
        BadgeItem(
            name = "Pro",
            icon = "💎",
            isUnlocked = expenses.any { it.amount > 1000 },
            desc = "Logged a big entry!"
        )
    }
}

@Composable
fun BadgeItem(name: String, icon: String, isUnlocked: Boolean, desc: String) {
    Card(
        modifier = Modifier.width(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(if (isUnlocked) icon else "🔒", style = MaterialTheme.typography.headlineSmall)
            Text(name, style = MaterialTheme.typography.labelMedium)
            if (isUnlocked) {
                Text(desc, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(top = 4.dp))
            }
        }
    }
}
