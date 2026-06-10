import java.util.Scanner;

/**
 * Student Grading System
 * Demonstrates OOP concepts: Encapsulation, Methods, Constructors
 * Author: Arth Kumar Das | ERP: RU-25-11807
 * Course: RU-100-01-00012 | Session: 2025-26
 */

// ─────────────────────────────────────────
//  Student Class (Core Entity)
// ─────────────────────────────────────────
class Student {

    // Private fields — Encapsulation
    private String name;
    private String rollNumber;
    private int[] marks;
    private static final int NUM_SUBJECTS = 4;

    // Parameterised Constructor
    public Student(String name, String rollNumber, int[] marks) {
        this.name       = name;
        this.rollNumber = rollNumber;
        this.marks      = marks;
    }

    // Method 1: Calculate average of all subject marks
    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    // Method 2: Assign grade based on average
    public String assignGrade(double average) {
        if (average >= 90) {
            return "A - Outstanding";
        } else if (average >= 75) {
            return "B - Good";
        } else if (average >= 60) {
            return "C - Average";
        } else if (average >= 50) {
            return "D - Below Average";
        } else {
            return "F - Fail";
        }
    }

    // Method 3: Display formatted student report
    public void displayReport() {
        double average = calculateAverage();
        String grade   = assignGrade(average);

        System.out.println("\n─────────────────────────────────────────");
        System.out.println(" STUDENT ACADEMIC REPORT");
        System.out.println("─────────────────────────────────────────");
        System.out.printf(" Roll Number   :  %s%n", rollNumber);
        System.out.printf(" Student Name  :  %s%n", name);

        System.out.println(" Marks         :  ");
        System.out.printf("  Physics     : %d%n", marks[0]);
        System.out.printf("  Chemistry   : %d%n", marks[1]);
        System.out.printf("  Math        : %d%n", marks[2]);
        System.out.printf("  Biology     : %d%n", marks[3]);

        System.out.printf(" Average       :  %.2f%n", average);
        System.out.printf(" Grade         :  %s%n", grade);
        System.out.println("─────────────────────────────────────────");
    }
}

// ─────────────────────────────────────────
//  Main Class — Program Entry Point
// ─────────────────────────────────────────
public class StudentGradingSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("       STUDENT GRADING SYSTEM");
        System.out.println("=========================================");

        
        // Accept student name
        System.out.print("Enter student name    :  ");
        String name = scanner.nextLine();

        // Accept student roll number
        System.out.print("Enter roll number      :  ");
        String rollNumber = scanner.nextLine();

        // Accept marks for each subject
        int[] marks = new int[4];
        System.out.println("Enter marks for each subject (0–100):");
        System.out.print("  Physics   :  ");
        marks[0] = scanner.nextInt();
        System.out.print("  Chemistry :  ");
        marks[1] = scanner.nextInt();
        System.out.print("  Math      :  ");
        marks[2] = scanner.nextInt();
        System.out.print("  Biology   :  ");
        marks[3] = scanner.nextInt();

        // Create Student object and display report
        Student student = new Student(name, rollNumber, marks);
        student.displayReport();

        scanner.close();
    }
}