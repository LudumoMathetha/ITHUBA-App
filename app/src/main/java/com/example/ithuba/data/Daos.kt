package com.example.ithuba.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * BudgetDao - This interface tells Room how to talk to the SQLite database.
 * I'm using SQL queries for the more complex stuff.
 */
@Dao
interface BudgetDao {
    
    // Check if user exists with this password - for Login
    @Query("SELECT * FROM users WHERE username = :username AND password = :password LIMIT 1")
    suspend fun login(username: String, password: String): User?

    // Register a new user
    @Insert
    suspend fun register(user: User)

    // Add a new category to the list
    @Insert
    suspend fun insertCategory(category: Category)

    // Get all categories so we can show them in a dropdown or list
    @Query("SELECT * FROM categories")
    fun getAllCategories(): Flow<List<Category>>

    // Save a new expense entry
    @Insert
    suspend fun insertExpense(expense: Expense)

    // Query to get expenses between two dates for the history report
    @Query("SELECT * FROM expenses WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getExpensesInPeriod(startDate: String, endDate: String): Flow<List<Expense>>

    /**
     * This query is a bit tricky. It joins categories and expenses 
     * and calculates the total spent per category using SUM().
     */
    @Query("""
        SELECT categories.name as categoryName, SUM(expenses.amount) as totalAmount 
        FROM categories 
        INNER JOIN expenses ON categories.id = expenses.categoryId 
        WHERE expenses.date BETWEEN :startDate AND :endDate 
        GROUP BY categories.name
    """)
    fun getCategoryTotals(startDate: String, endDate: String): Flow<List<CategoryTotal>>

    // Save or update the monthly budget goal
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: Goal)

    // Find the goal for a specific month
    @Query("SELECT * FROM goals WHERE month = :month")
    suspend fun getGoalForMonth(month: String): Goal?
}

/**
 * Data class for the category totals report. 
 * Room uses this to map the result of the JOIN query above.
 */
data class CategoryTotal(
    val categoryName: String,
    val totalAmount: Double
)
