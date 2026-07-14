package com.codegnan.sms.app;

import java.sql.SQLException;
import java.util.List;

import com.codegnan.sms.exceptions.StudentNotFoundException;
import com.codegnan.sms.model.Student;
import com.codegnan.sms.service.StudentService;
import com.codegnan.sms.service.StudentServiceImpl;

/**
 * StudentAppWithoutSwitch — plain, straight-line demo (no menu, no switch).
 * Runs every CRUD operation once, in order, purely through the Service layer.
 * Package : com.codegnan.jdbc.app
 */
public class StudentAppWithoutSwitch {

    public static void main(String[] args) {
        StudentService service = new StudentServiceImpl();

        try {
            // ── CREATE ──────────────────────────────────────────────────
            System.out.println("\n=== INSERT ===");
            Student s1 = new Student("Arun Prasad",  "Advanced Java", 87.0, "arun@codegnan.com");
            Student s2 = new Student("Deepika Rao",  "Spring Boot",   82.5, "deepika@codegnan.com");
            service.addStudent(s1);
            service.addStudent(s2);
            System.out.println("s1 inserted with ID: " + s1.getStudentId());
            System.out.println("s2 inserted with ID: " + s2.getStudentId());

            // ── READ ALL ─────────────────────────────────────────────────
            System.out.println("\n=== SELECT ALL ===");
            service.getAllStudents().forEach(System.out::println);

            // ── READ BY ID ────────────────────────────────────────────────
            System.out.println("\n=== SELECT BY ID ===");
            Student found = service.getStudentById(s1.getStudentId());
            System.out.println(found);

            // ── READ BY COURSE ────────────────────────────────────────────
            System.out.println("\n=== SELECT BY COURSE (Advanced Java) ===");
            List<Student> ajStudents = service.getStudentsByCourse("Advanced Java");
            ajStudents.forEach(System.out::println);

            // ── UPDATE ────────────────────────────────────────────────────
            System.out.println("\n=== UPDATE ===");
            int updated = service.updateStudentMarks(s1.getStudentId(), 92.0);
            System.out.println("Rows updated: " + updated);
            System.out.println("After update: " + service.getStudentById(s1.getStudentId()));

            // ── DELETE ────────────────────────────────────────────────────
            System.out.println("\n=== DELETE ===");
            int deleted = service.deleteStudent(s2.getStudentId());
            System.out.println("Rows deleted: " + deleted);

            // ── Try fetching the deleted student → triggers our custom exception ──
            System.out.println("\n=== SELECT DELETED STUDENT (expect Not Found) ===");
            service.getStudentById(s2.getStudentId());

            // ── FINAL STATE ───────────────────────────────────────────────
            System.out.println("\n=== FINAL STATE ===");
            service.getAllStudents().forEach(System.out::println);

        } catch (StudentNotFoundException e) {
            System.err.println("Student lookup failed: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database error [" + e.getSQLState() + "]: " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }
}
