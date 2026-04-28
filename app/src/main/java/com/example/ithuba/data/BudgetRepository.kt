package com.example.ithuba.data

import kotlinx.coroutines.flow.Flow

/**
 * BudgetRepository - This class handles the data logic.
 * The lecture slides said it's better to use a Repository to separate 
 * the database from the rest of the app code.
 */
class BudgetRepository(private val budgetDao: BudgetDao) {

    // Get all categories as a Flow so it updates automatically
    val allCategories: Flow<List<Category>> = budgetDao.getAllCategories()

    // Pass-through functions to the DAO
    suspend fun login(user: String, pass: String) = budgetDao.login(user, pass)
    
    suspend fun register(user: User) = budgetDao.register(user)

    suspend fun addCategory(name: String) = budgetDao.insertCategory(Category(name = name))

    suspend fun addExpense(expense: Expense) = budgetDao.insertExpense(expense)

    // Get expenses for a specific period of time
    fun getExpenses(start: String, end: String) = budgetDao.getExpensesInPeriod(start, end)

    // Get the summary of spending per category
    fun getCategoryTotals(start: String, end: String) = budgetDao.getCategoryTotals(start, end)

    // Set the monthly spending goals
    suspend fun setGoal(month: String, min: Double, max: Double) = 
        budgetDao.insertGoal(Goal(month, min, max))

    // Fetch the goal for the selected month
    suspend fun getGoal(month: String) = budgetDao.getGoalForMonth(month)
}
