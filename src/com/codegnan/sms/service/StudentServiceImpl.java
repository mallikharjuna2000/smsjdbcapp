package com.codegnan.sms.service;

import java.sql.SQLException;
import java.util.List;

import com.codegnan.sms.dao.StudentDao;
import com.codegnan.sms.dao.StudentDaoImpl;
import com.codegnan.sms.exceptions.StudentNotFoundException;
import com.codegnan.sms.model.Student;

/**
 * StudentServiceImpl — implements business rules/validation and delegates
 * actual database work to StudentDaoImpl. The application (main) layer never
 * talks to the DAO directly — it only ever calls this service. Package :
 * com.codegnan.jdbc.service.impl
 */
public class StudentServiceImpl implements StudentService {

	private final StudentDao studentDao = new StudentDaoImpl();

	@Override
	public int addStudent(Student student) throws SQLException {
		validateStudent(student);
		return studentDao.insertStudent(student);
	}

	@Override
	public List<Student> getAllStudents() throws SQLException {
		return studentDao.getAllStudents();
	}

	@Override
	public Student getStudentById(int studentId) throws SQLException, StudentNotFoundException {
		validateStudentId(studentId);
		return studentDao.getStudentById(studentId);
	}

	@Override
	public List<Student> getStudentsByCourse(String course) throws SQLException {
		if (course == null || course.trim().isEmpty()) {
			throw new IllegalArgumentException("Course name must not be empty.");
		}
		return studentDao.getStudentsByCourse(course);
	}

	@Override
	public int updateStudentMarks(int studentId, double newMarks) throws SQLException, StudentNotFoundException {
		validateStudentId(studentId);
		if (newMarks < 0 || newMarks > 100) {
			throw new IllegalArgumentException("Marks must be between 0 and 100.");
		}
		return studentDao.updateStudentMarks(studentId, newMarks);
	}

	@Override
	public int deleteStudent(int studentId) throws SQLException, StudentNotFoundException {
		validateStudentId(studentId);
		return studentDao.deleteStudent(studentId);
	}

	// ── private validation helpers ─────────────────────────────────────────
	private void validateStudent(Student student) {
		if (student == null) {
			throw new IllegalArgumentException("Student must not be null.");
		}
		if (student.getName() == null || student.getName().trim().isEmpty()) {
			throw new IllegalArgumentException("Student name must not be empty.");
		}
		if (student.getCourse() == null || student.getCourse().trim().isEmpty()) {
			throw new IllegalArgumentException("Course must not be empty.");
		}
		if (student.getMarks() < 0 || student.getMarks() > 100) {
			throw new IllegalArgumentException("Marks must be between 0 and 100.");
		}
		if (student.getEmail() == null || !student.getEmail().contains("@")) {
			throw new IllegalArgumentException("A valid email is required.");
		}
	}

	private void validateStudentId(int studentId) {
		if (studentId <= 0) {
			throw new IllegalArgumentException("Student ID must be a positive number.");
		}
	}
}
