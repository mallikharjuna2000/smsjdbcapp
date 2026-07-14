package com.codegnan.sms.exceptions;



/**
 * StudentNotFoundException — custom checked exception thrown whenever a
 * lookup, update, or delete is attempted for a student ID that does not
 * exist in the students table.
 * Package : com.codegnan.jdbc.exception
 */
public class StudentNotFoundException extends Exception {

    private final int studentId;

    public StudentNotFoundException(int studentId) {
        super("Student not found with ID: " + studentId);
        this.studentId = studentId;
    }

    public StudentNotFoundException(String message) {
        super(message);
        this.studentId = -1;
    }

    public StudentNotFoundException(String message, Throwable cause) {
        super(message, cause);
        this.studentId = -1;
    }

    public int getStudentId() {
        return studentId;
    }
}
