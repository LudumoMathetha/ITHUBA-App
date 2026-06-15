Ithuba Budget Tracker App

 Student Team Details

Name: Ludumo Mathetha and Chulumanco Iviwe Ngongomana
Module:Open source coding
Assignment:Portfolio of Evidence – Part 2

 Overview

Ithuba is a personal budget tracking mobile application developed using Kotlin in Android Studio.
The purpose of the application is to help users record and monitor their daily expenses in a simple and user-friendly way.

The app allows users to input expense details and view them in a structured list, helping them better understand their spending habits.

Features

Add a new expense (amount and description)
 View all saved expenses
 Data stored locally using Room Database
Input validation to prevent errors
 User-friendly interface

Technologies Used

 Kotlin
 Android Studio
 Room Database (SQLite)
 RecyclerView

 How the App Works

The application uses Room Database for local data storage. It consists of three main components:

Entity: Defines the structure of the expense data
DAO (Data Access Object):Handles database operations such as inserting and retrieving data
Database Class:Connects the Entity and DAO

When a user enters an expense and clicks the save button, the data is stored in the database.
The RecyclerView then retrieves and displays all saved expenses dynamically.

 How to Run the App

1. Open the project in Android Studio
2. Build and run the application
3. Enter an expense amount and description
4. Click “Save Expense”
5. Click “View Expenses” to see saved data

 Video Demonstration

Watch the full demonstration here: https://youtu.be/mevlPotR2p0?si=-59ybnfqHz5B3aPd


Additional Notes

The app stores data locally and does not require an internet connection
Basic validation is implemented to prevent empty inputs
The project demonstrates the use of core Android development concepts

Future Improvements

Add categories for expenses
Add date and time tracking
Include graphs and reports
Implement user authentication

 Conclusion

This project successfully demonstrates the use of Kotlin, Room Database, and RecyclerView to build a functional mobile application.
It provides a simple but effective solution for tracking personal expenses.
