package com.codegnan.sms.service;



import java.sql.SQLException;
import java.util.List;

import com.codegnan.sms.exceptions.StudentNotFoundException;
import com.codegnan.sms.model.Student;

/**
 * StudentService — business layer contract sitting between the
 * application (UI/main) layer and the DAO (persistence) layer.
 * All validation of input data belongs here, not in the DAO.
 * Package : com.codegnan.jdbc.service
 */
public interface StudentService {

    // CREATE — validates the student, then delegates to the DAO
    int addStudent(Student student) throws SQLException;

    // READ — retrieve all students
    List<Student> getAllStudents() throws SQLException;

    // READ — retrieve by primary key; throws if the ID does not exist
    Student getStudentById(int studentId) throws SQLException, StudentNotFoundException;

    // READ — retrieve by course name
    List<Student> getStudentsByCourse(String course) throws SQLException;

    // UPDATE — validates marks, then delegates to the DAO
    int updateStudentMarks(int studentId, double newMarks)
            throws SQLException, StudentNotFoundException;

    // DELETE — remove a student by primary key; throws if the ID does not exist
    int deleteStudent(int studentId) throws SQLException, StudentNotFoundException;
}
