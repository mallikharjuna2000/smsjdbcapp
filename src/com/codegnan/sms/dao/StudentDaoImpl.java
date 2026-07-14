package com.codegnan.sms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.sms.util.DbConnection;
import com.codegnan.sms.exceptions.StudentNotFoundException;
import com.codegnan.sms.model.Student;

/**
 * StudentDaoImpl — full PreparedStatement-based CRUD implementation.
 * Uses DbConnection.getConnection() for every database call.
 * Package : com.codegnan.jdbc.dao.impl
 */
public class StudentDaoImpl implements StudentDao {

    // ── SQL constants (one place to maintain all queries) ─────────────────
    private static final String INSERT_SQL =
        "INSERT INTO students (name, course, marks, email) VALUES (?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL =
        "SELECT student_id, name, course, marks, email FROM students ORDER BY student_id";
    private static final String SELECT_BY_ID_SQL =
        "SELECT student_id, name, course, marks, email FROM students WHERE student_id = ?";
    private static final String SELECT_BY_COURSE_SQL =
        "SELECT student_id, name, course, marks, email FROM students WHERE course = ?";
    private static final String UPDATE_SQL =
        "UPDATE students SET marks = ? WHERE student_id = ?";
    private static final String DELETE_SQL =
        "DELETE FROM students WHERE student_id = ?";

    // ── Private helper — map one ResultSet row to a Student ───────────────
    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
            rs.getInt("student_id"),
            rs.getString("name"),
            rs.getString("course"),
            rs.getDouble("marks"),
            rs.getString("email")
        );
    }

    // ── CREATE ───────────────────────────────────────────────────────────
    @Override
    public int insertStudent(Student student) throws SQLException {
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getCourse());
            ps.setDouble(3, student.getMarks());
            ps.setString(4, student.getEmail());

            int rows = ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    student.setStudentId(keys.getInt(1));
                }
            }
            return rows;
        }
    }

    // ── READ ALL ─────────────────────────────────────────────────────────
    @Override
    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs         = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    // ── READ BY ID ───────────────────────────────────────────────────────
    @Override
    public Student getStudentById(int studentId) throws SQLException, StudentNotFoundException {
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        throw new StudentNotFoundException(studentId);
    }

    // ── READ BY COURSE ───────────────────────────────────────────────────
    @Override
    public List<Student> getStudentsByCourse(String course) throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_COURSE_SQL)) {

            ps.setString(1, course);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    // ── UPDATE ───────────────────────────────────────────────────────────
    @Override
    public int updateStudentMarks(int studentId, double newMarks)
            throws SQLException, StudentNotFoundException {
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_SQL)) {

            ps.setDouble(1, newMarks);
            ps.setInt(2, studentId);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new StudentNotFoundException(studentId);
            }
            return rows;
        }
    }

    // ── DELETE ───────────────────────────────────────────────────────────
    @Override
    public int deleteStudent(int studentId) throws SQLException, StudentNotFoundException {
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, studentId);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new StudentNotFoundException(studentId);
            }
            return rows;
        }
    }
}
