package com.example.ithuba.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * AppDatabase - This is the main database class.
 * I'm listing all my entities here and setting the version to 1.
 */
@Database(entities = [User::class, Category::class, Expense::class, Goal::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    
    // This function returns the Dao so we can use it
    abstract fun budgetDao(): BudgetDao

    companion object {
        // Singleton pattern so we don't open multiple database connections at once
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            // If the instance is null, create it
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "budget_tracker_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
