package com.codegnan.sms.dao;

import java.sql.SQLException;
import java.util.List;

import com.codegnan.sms.exceptions.StudentNotFoundException;
import com.codegnan.sms.model.Student;

/**
 * StudentDao — contract for all CRUD operations on Student. The implementation
 * class (StudentDaoImpl) contains all JDBC code. This interface will later
 * become a JpaRepository in Spring Data JPA (Day 31). Package :
 * com.codegnan.jdbc.dao
 */
public interface StudentDao {

	// CREATE — inserts one student and populates its auto-generated studentId
	int insertStudent(Student student) throws SQLException;

	// READ — retrieve all students
	List<Student> getAllStudents() throws SQLException;

	// READ — retrieve by primary key; throws if the ID does not exist
	Student getStudentById(int studentId) throws SQLException, StudentNotFoundException;

	// READ — retrieve by course name
	List<Student> getStudentsByCourse(String course) throws SQLException;

	// UPDATE — change marks for a given student ID; throws if the ID does not exist
	int updateStudentMarks(int studentId, double newMarks) throws SQLException, StudentNotFoundException;

	// DELETE — remove a student by primary key; throws if the ID does not exist
	int deleteStudent(int studentId) throws SQLException, StudentNotFoundException;
}
