package com.example.ithuba.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ithuba.BudgetViewModel

/**
 * AddExpenseScreen - Where users log their spending.
 * I included fields for date, times, and category as per the task requirements.
 */
@Composable
fun AddExpenseScreen(viewModel: BudgetViewModel) {
    // State variables for our form fields
    var amount by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("2024-10-25") }
    var startTime by remember { mutableStateOf("09:00") }
    var endTime by remember { mutableStateOf("10:00") }
    var description by remember { mutableStateOf("") }
    var selectedCategoryId by remember { mutableIntStateOf(-1) }
    var photoUri by remember { mutableStateOf<Uri?>(null) }
    
    val categories by viewModel.allCategories.observeAsState(emptyList())
    var expanded by remember { mutableStateOf(false) }

    // This launcher allows us to pick a photo from the gallery
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        photoUri = uri
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("Log an Expense", style = MaterialTheme.typography.headlineSmall)
        }

        // Amount Input - student note: "Used Number decimal keyboard so user can only type numbers"
        item {
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Amount (R)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Date input
        item {
            OutlinedTextField(
                value = date,
                onValueChange = { date = it },
                label = { Text("Date (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Time inputs side-by-side
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = startTime,
                    onValueChange = { startTime = it },
                    label = { Text("Start Time") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = endTime,
                    onValueChange = { endTime = it },
                    label = { Text("End Time") },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Description input
        item {
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description (What did you buy?)") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Dropdown to select a category
        item {
            Box {
                val selectedCat = categories.find { it.id == selectedCategoryId }
                OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(selectedCat?.name ?: "Select Category")
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.name) },
                            onClick = {
                                selectedCategoryId = category.id
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        // Button to launch the photo picker
        item {
            Button(onClick = { launcher.launch("image/*") }) {
                Text(if (photoUri == null) "Add Photograph (Optional)" else "Photo Selected ✅")
            }
        }

        // Save Button - student note: "Check for invalid inputs before saving!"
        item {
            Button(
                onClick = {
                    val amt = amount.toDoubleOrNull()
                    if (amt != null && selectedCategoryId != -1) {
                        viewModel.addExpense(
                            amt, date, startTime, endTime, description, selectedCategoryId, photoUri?.toString()
                        )
                        // Reset the form so the user can enter another one
                        amount = ""; description = ""; photoUri = null
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Expense Entry")
            }
        }
    }
}
