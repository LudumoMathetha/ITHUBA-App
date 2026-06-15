Ithuba Budget Tracker App
---
 About the Application

Ithuba is a personal budget tracking mobile application developed using Kotlin in Android Studio.

The word Ithuba means "Opportunity", symbolising the opportunity for users to improve their financial habits and make better spending decisions.

The application was created to help users:

* Record expenses.
* Track spending habits.
* Set financial goals.
* Monitor their progress visually.
* Encourage responsible budgeting through gamification.

---

 Purpose of the Application

The purpose of the Ithuba Budget Tracker App is to provide users with a simple and user-friendly platform for managing their finances.

The app allows users to:

 Create expense records.

 Organise expenses into categories.

 View spending history.

 Monitor spending goals.

 Analyse spending through reports and graphs.

 Earn rewards for positive financial behaviour.

---

 Technologies Used

* Kotlin
* Android Studio
* Room Database
* RecyclerView
* SQLite
* Git
* GitHub
* GitHub Actions
* MPAndroidChart

---

 Design Considerations

During development, several design principles were considered.

 1. User-Friendly Interface

The application was designed to be simple and easy to navigate so that users can quickly record expenses without confusion.

 2. Offline Functionality

Room Database was selected because it allows data to be stored locally without requiring an internet connection.

 3. Data Persistence

Room Database ensures that expense information remains available even after closing the application.

 4. Error Handling

Input validation was implemented to prevent empty fields and reduce application crashes.

5. Maintainability

The project structure was divided into Activities, Adapters, Entities, DAOs, and Layout files to improve readability and future maintenance.

6. Scalability

The design allows future enhancements to be added without major changes to the existing system.

---

 Database Implementation

The application uses Room Database for local storage.

Room consists of:

 Entity

Defines the structure of the data stored in the database.

 DAO (Data Access Object)

Handles inserting, retrieving and updating records.

 Database Class

Connects all components of the database together.

---

Core Features

* Add expenses.
* View expense history.
* Categorise expenses.
* Set minimum and maximum goals.
* Store data locally using Room Database.
* Display reports and graphs.
* Input validation and error handling.

---

Custom Features Implemented

Apart from the required features, I independently designed additional functionality to improve the user experience.

---

 Money Badge

This badge rewards users who stay within their budget goals.

Purpose:

Encourage responsible financial behaviour.

---

 🏠 Home Badge

This badge rewards users for regularly using the application.

Purpose:

Promote user engagement and continued use of the app.

---

📜 History Badge

This badge rewards users for maintaining a consistent expense history.

Purpose:

Encourage users to record expenses regularly.

---

 Reports Feature

The Reports feature allows users to:

* View spending summaries.
* Analyse spending patterns.
* View category totals.
* Display graphs showing spending behaviour.
* Compare spending against minimum and maximum goals.

 Visual Goal Tracking

The application visually shows whether the user is:

* Below the minimum goal.
* Within the desired budget range.
* Above the maximum goal.

This allows users to monitor their financial performance more effectively.

---

 Use of Git and GitHub

Git and GitHub were used throughout development for version control.

GitHub was used to:

* Store project files.
* Track code changes.
* Manage project history.
* Back up the application.
* Demonstrate professional software development practices.

Regular commits were made during development to record progress.

---

GitHub Actions

GitHub Actions was implemented to automate project tasks.

Benefits of GitHub Actions:

* Automatically builds the application.
* Detects build errors early.
* Ensures the project works on different environments.
* Supports Continuous Integration (CI).

GitHub Actions improves reliability and code quality.

---

Testing

Testing was performed throughout development to verify:

* Expense saving.
* Data retrieval.
* Navigation between screens.
* Input validation.
* RecyclerView functionality.
* Room Database operations.

---

Video Demonstration

YouTube link:
https://youtube.com/shorts/XEE_FM3Pdu4?si=2GTMtbEI96o8U29z

---
 Conclusion

The Ithuba Budget Tracker App successfully demonstrates the use of Android development concepts such as Kotlin, Room Database, RecyclerView, GitHub, and GitHub Actions.

The application not only meets the required specifications but also includes additional features such as custom badges and reporting tools to improve user engagement and enhance the overall budgeting experience.
