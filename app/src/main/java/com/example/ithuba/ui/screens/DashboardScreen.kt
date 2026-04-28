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
    }
}
