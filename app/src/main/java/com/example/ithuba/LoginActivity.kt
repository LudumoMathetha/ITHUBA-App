package com.example.ithuba

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider

/**
 * LoginActivity - This is the starting point of the app.
 * I used a standard Activity and XML layout here as required by the assignment.
 */
class LoginActivity : ComponentActivity() {
    private lateinit var viewModel: BudgetViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Linking the Java code to our XML layout file
        setContentView(R.layout.activity_login)

        // Getting the ViewModel instance
        viewModel = ViewModelProvider(this)[BudgetViewModel::class.java]

        // Finding UI elements by their IDs from the XML
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        // Login button click event handling
        btnLogin.setOnClickListener {
            val user = etUsername.text.toString()
            val pass = etPassword.text.toString()

            // Making sure inputs aren't empty so it doesn't crash
            if (user.isNotEmpty() && pass.isNotEmpty()) {
                viewModel.login(user, pass) { success ->
                    if (success) {
                        // Using an Intent to move to the MainActivity Dashboard
                        val intent = Intent(this, MainActivity::class.java)
                        startActivity(intent)
                        finish() // Closing the login screen
                    } else {
                        Toast.makeText(this, "Invalid credentials! Please try again.", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                Toast.makeText(this, "Don't leave fields empty!", Toast.LENGTH_SHORT).show()
            }
        }

        // Quick register logic for testing
        tvRegister.setOnClickListener {
            val user = etUsername.text.toString()
            val pass = etPassword.text.toString()
            if (user.isNotEmpty() && pass.isNotEmpty()) {
                viewModel.register(user, pass)
                Toast.makeText(this, "Registered! Now you can login.", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Enter username and password to register", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
