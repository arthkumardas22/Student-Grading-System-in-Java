# Student Grading System

A Java-based student grading management system that calculates grades, percentages, and academic performance metrics. Designed for semester 2 Computer Science coursework.

## Project Structure

- `StudentGradingSystem.java` — Main application class with core grading logic
- `Student.java` — Student data model class
- `README.md` — Project documentation

## Features

- Add student details with name, roll number, and marks for multiple subjects
- Automatically calculate total marks and percentage
- Assign grades based on percentage
- Determine pass/fail status
- View all student records
- Search and filter students
- Calculate class statistics (average, highest performer, etc.)
- Input validation and error handling

## How to Run

1. Compile the Java files:
   ```
   javac StudentGradingSystem.java Student.java
   ```

2. Run the application:
   ```
   java StudentGradingSystem
   ```

3. Follow the menu prompts to:
   - Add new students
   - View student records
   - Calculate grades and percentages
   - Generate performance reports

## Grade Calculation

- **Percentage** = (Total Marks / Maximum Marks) × 100
- **Grade Assignment**:
  - A: 90-100%
  - B: 80-89%
  - C: 70-79%
  - D: 60-69%
  - F: Below 60%

## Notes

This is a command-line Java application suitable for educational purposes. It demonstrates core object-oriented programming concepts including classes, methods, and data management.
