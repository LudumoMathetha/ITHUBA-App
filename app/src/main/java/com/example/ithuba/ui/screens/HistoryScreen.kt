package com.example.ithuba.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.ithuba.BudgetViewModel
import com.example.ithuba.data.CategoryTotal
import com.example.ithuba.data.Expense

/**
 * HistoryScreen - View spending history and category totals.
 * Users can select a date range to filter the results.
 */
@Composable
fun HistoryScreen(viewModel: BudgetViewModel) {
    // Range selection - student note: "Filtering data by date"
    var startDate by remember { mutableStateOf("2024-10-01") }
    var endDate by remember { mutableStateOf("2024-10-31") }
    
    // Observing state from the ViewModel
    val expenses by viewModel.getExpenses(startDate, endDate).observeAsState(emptyList())
    val categoryTotals by viewModel.getCategoryTotals(startDate, endDate).observeAsState(emptyList())

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Spending History", style = MaterialTheme.typography.headlineSmall)
            // Inputs for the date filter
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = startDate,
                    onValueChange = { startDate = it },
                    label = { Text("Start Date") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("End Date") },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Summary Section: Category Totals
        item {
            Text("Spending per Category:", style = MaterialTheme.typography.titleMedium)
        }

        items(categoryTotals) { total ->
            CategoryTotalItem(total)
        }

        // Detailed Section: Individual Expense List
        item {
            Text("Detailed Entries:", style = MaterialTheme.typography.titleMedium)
        }

        items(expenses) { expense ->
            ExpenseItem(expense)
        }
    }
}

/**
 * Card component for displaying category totals.
 */
@Composable
fun CategoryTotalItem(total: CategoryTotal) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(total.categoryName)
            Text("Total: R${total.totalAmount}", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

/**
 * Detailed view of an expense entry.
 */
@Composable
fun ExpenseItem(expense: Expense) {
    val context = LocalContext.current
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("Date: ${expense.date}", style = MaterialTheme.typography.labelSmall)
                Text("Time: ${expense.startTime} - ${expense.endTime}", style = MaterialTheme.typography.labelSmall)
            }
            Text("Amount: R${expense.amount}", style = MaterialTheme.typography.titleMedium)
            Text("Info: ${expense.description}")
            
            // If the user added a photo, show a link to view it
            if (expense.photoUri != null) {
                Text(
                    text = "📷 View Receipt/Photo", 
                    color = MaterialTheme.colorScheme.primary, 
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.clickable {
                        // Using an Intent to view the image in an external app
                        val intent = Intent(Intent.ACTION_VIEW).apply {
                            data = Uri.parse(expense.photoUri)
                            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
                        }
                        context.startActivity(intent)
                    }.padding(top = 8.dp)
                )
            }
        }
    }
}
