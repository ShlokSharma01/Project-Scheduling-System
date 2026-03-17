# Project Scheduling System

A comprehensive Java-based project management and scheduling system for **ProManage Solutions Pvt. Ltd**. This application uses a Greedy Algorithm to optimally schedule projects within a limited 5-day workweek, maximizing the total weekly revenue while respecting project deadlines and daily capacity constraints.

## 🚀 Features

- **Optimal Scheduling (Greedy Algorithm):** Automatically generates the best possible schedule for a 5-day week to maximize revenue. Sorts projects by expected revenue (descending) and schedules them as close to their deadlines as possible.
- **Machine Learning Integration:** Uses a simulated Machine Learning Model (`MLScoringModel.java`) to give an AI-powered "success score" to each project based on its deadline and expected revenue, aiding in advanced decision-making.
- **PostgreSQL Database:** Persistent storage for all projects using JDBC. You can safely restart the application without losing any project data.
- **Interactive Console Interface:** A user-friendly, menu-driven CLI for adding projects, viewing the database, and generating the optimal schedule.

## 📁 Project Structure

- `Main.java`: The core entry point containing the CLI and the main application loop.
- `Project.java`: POJO class representing a software project (Title, Deadline, Expected Revenue, ID).
- `DatabaseManager.java`: Handles all PostgreSQL JDBC connections, inserts (`addProject`), and retrievals (`getAllProjects`).
- `Scheduler.java`: Contains the Greedy Algorithm logic for generating the `generateWeeklySchedule`.
- `MLScoringModel.java`: A basic scoring mechanism evaluating the quality of a project.

## 🛠️ Prerequisites

1. **Java Development Kit (JDK) 8 or higher**
2. **PostgreSQL Database** installed and running on `localhost:5432`.
3. **PostgreSQL JDBC Driver** configured in your system `CLASSPATH` or provided during compilation/execution.

## ⚙️ Database Setup

Run the following SQL commands in your PostgreSQL environment (pgAdmin or psql) to set up the necessary tables:

```sql
-- Create the database
CREATE DATABASE promanage;

-- Connect to the database and run this table creation script:
CREATE TABLE projects (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    deadline INT NOT NULL,
    expected_revenue DOUBLE PRECISION NOT NULL
);
```
*(Make sure to update the credentials in `DatabaseManager.java` if your PostgreSQL username/password is different from the default).*

## 💻 How to Run

1. **Clone the repository:**
   ```bash
   git clone <your-repository-url>
   cd <repository-directory>
   ```

2. **Compile the Java files:**
   Ensure you have the PostgreSQL JDBC driver available.
   ```bash
   javac *.java
   ```

3. **Run the Application:**
   ```bash
   java Main
   ```

## 🧠 Algorithm Explanation (For Viva/Presentation)

The scheduling system uses a **Greedy Algorithm**:
1. It retrieves all pending projects from the PostgreSQL database.
2. It sorts them in descending order of their `Expected Revenue`. This acts as our greedy choice: we always want to attempt to schedule the most profitable project first.
3. It tries to assign each project to the latest available slot starting from its deadline down to day 1. This leaves earlier slots open for projects with tighter deadlines.
4. **Time Complexity:** `O(N log N)` for sorting the projects, and `O(N * D)` for scheduling, where `N` is the number of projects and `D` is the max deadline. Total Time Complexity is `O(N log N)` as `D` is a small constant (5).

## 📝 License

This project is created for educational purposes. Feel free to use and modify it!
