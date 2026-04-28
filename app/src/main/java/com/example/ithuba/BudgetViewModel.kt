package com.example.ithuba

import android.app.Application
import androidx.lifecycle.*
import com.example.ithuba.data.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.asLiveData

/**
 * BudgetViewModel - This class connects the UI to the Data.
 * I'm using an AndroidViewModel so I can access the Application context 
 * to initialize the database.
 */
class BudgetViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: BudgetRepository
    val allCategories: LiveData<List<Category>>

    // State flow to keep track of the current user logged in
    private val _loggedInUser = MutableStateFlow<User?>(null)
    val loggedInUser: StateFlow<User?> = _loggedInUser

    init {
        // Setup the database and repository when the ViewModel starts
        val dao = AppDatabase.getDatabase(application).budgetDao()
        repository = BudgetRepository(dao)
        
        // Converting Flow to LiveData so Compose can observe it easily
        allCategories = repository.allCategories.asLiveData()
    }

    /**
     * Handles the login check. I'm using a callback for the result
     * so the Activity knows if it should switch screens.
     */
    fun login(user: String, pass: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val u = repository.login(user, pass)
            if (u != null) {
                _loggedInUser.value = u
                onResult(true)
            } else {
                onResult(false)
            }
        }
    }

    // Creating a new user account
    fun register(user: String, pass: String) {
        viewModelScope.launch {
            repository.register(User(username = user, password = pass))
        }
    }

    // Adding a new category like "Bills" or "Groceries"
    fun addCategory(name: String) {
        viewModelScope.launch {
            repository.addCategory(name)
        }
    }

    /**
     * Saving a new expense. I'm wrapping all the fields into an Expense object
     * and sending it to the repository.
     */
    fun addExpense(
        amount: Double,
        date: String,
        start: String,
        end: String,
        desc: String,
        catId: Int,
        photo: String?
    ) {
        viewModelScope.launch {
            repository.addExpense(Expense(
                amount = amount,
                date = date,
                startTime = start,
                endTime = end,
                description = desc,
                categoryId = catId,
                photoUri = photo
            ))
        }
    }

    // Get expenses list as LiveData for a specific date range
    fun getExpenses(start: String, end: String): LiveData<List<Expense>> {
        return repository.getExpenses(start, end).asLiveData()
    }

    // Get the summary data for the report screen
    fun getCategoryTotals(start: String, end: String): LiveData<List<CategoryTotal>> {
        return repository.getCategoryTotals(start, end).asLiveData()
    }

    // Save the min and max monthly goals
    fun setGoal(month: String, min: Double, max: Double) {
        viewModelScope.launch {
            repository.setGoal(month, min, max)
        }
    }
    
    // Check what the goal was for a month
    suspend fun getGoal(month: String): Goal? {
        return repository.getGoal(month)
    }
}
