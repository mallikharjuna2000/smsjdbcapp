package com.codegnan.sms.app;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.codegnan.sms.exceptions.StudentNotFoundException;
import com.codegnan.sms.model.Student;
import com.codegnan.sms.service.StudentService;
import com.codegnan.sms.service.StudentServiceImpl;

/**
 * StudentAppWithSwitch — interactive, menu-driven console application.
 * Uses a Scanner + traditional switch-case inside a loop so the user can
 * repeatedly pick an operation until they choose to exit.
 * Package : com.codegnan.jdbc.app
 */
public class StudentAppWithSwitch {

    private static final Scanner sc = new Scanner(System.in);
    private static final StudentService service = new StudentServiceImpl();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    insertStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    viewStudentById();
                    break;
                case 4:
                    viewStudentsByCourse();
                    break;
                case 5:
                    updateStudentMarks();
                    break;
                case 6:
                    deleteStudent();
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 7.");
            }
        }
        sc.close();
    }

    // ── Menu ────────────────────────────────────────────────────────────
    private static void printMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. View Student By ID");
        System.out.println("4. View Students By Course");
        System.out.println("5. Update Student Marks");
        System.out.println("6. Delete Student");
        System.out.println("7. Exit");
    }

    // ── Menu actions — each wraps the service call with its own try/catch ──
    private static void insertStudent() {
        try {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter course: ");
            String course = sc.nextLine();
            double marks = readDouble("Enter marks: ");
            System.out.print("Enter email: ");
            String email = sc.nextLine();

            Student student = new Student(name, course, marks, email);
            service.addStudent(student);
            System.out.println("Student added successfully with ID: " + student.getStudentId());

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        try {
            List<Student> students = service.getAllStudents();
            if (students.isEmpty()) {
                System.out.println("No students found.");
            } else {
                students.forEach(System.out::println);
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }

    private static void viewStudentById() {
        try {
            int id = readInt("Enter student ID: ");
            Student student = service.getStudentById(id);
            System.out.println(student);
        } catch (StudentNotFoundException e) {
            System.err.println(e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }

    private static void viewStudentsByCourse() {
        try {
            System.out.print("Enter course name: ");
            String course = sc.nextLine();
            List<Student> students = service.getStudentsByCourse(course);
            if (students.isEmpty()) {
                System.out.println("No students found for course: " + course);
            } else {
                students.forEach(System.out::println);
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }

    private static void updateStudentMarks() {
        try {
            int id = readInt("Enter student ID: ");
            double marks = readDouble("Enter new marks: ");
            int rows = service.updateStudentMarks(id, marks);
            System.out.println("Rows updated: " + rows);
        } catch (StudentNotFoundException e) {
            System.err.println(e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        try {
            int id = readInt("Enter student ID to delete: ");
            int rows = service.deleteStudent(id);
            System.out.println("Rows deleted: " + rows);
        } catch (StudentNotFoundException e) {
            System.err.println(e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }

    // ── Input helpers ───────────────────────────────────────────────────
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid whole number: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine(); // consume leftover newline
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        double value = sc.nextDouble();
        sc.nextLine(); // consume leftover newline
        return value;
    }
}
