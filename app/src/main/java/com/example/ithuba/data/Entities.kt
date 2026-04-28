package com.example.ithuba.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * User Entity - This is for the login part of our project.
 * I'm storing the username and password here so Room can save them in a table.
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // Auto incrementing the ID so it's unique
    val username: String,
    val password: String 
)

/**
 * Category Entity - To group expenses like "Food", "Rent", etc.
 * The lecturer said we need to categorize things, so here it is!
 */
@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
)

/**
 * Expense Entity - This holds all the details for a single money entry.
 * I added the amount field because I forgot it the first time lol.
 */
@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amount: Double, 
    val date: String, // Storing as string because parsing dates is hard
    val startTime: String,
    val endTime: String,
    val description: String,
    val categoryId: Int, // This links to the Category table
    val photoUri: String? = null // Using a string to store the image path
)

/**
 * Goal Entity - To keep track of how much the user wants to spend.
 * I'm using the month as a primary key like "2024-10" so we only have one goal per month.
 */
@Entity(tableName = "goals")
data class Goal(
    @PrimaryKey val month: String,
    val minGoal: Double,
    val maxGoal: Double
)
