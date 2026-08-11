package com.skillsync.service;

import com.skillsync.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    // Create Student
    Student saveStudent(Student student);

    // Get All Students
    List<Student> getAllStudents();

    // Get Student By ID
    Optional<Student> getStudentById(Long id);

    // Update Student
    Student updateStudent(Long id, Student student);

    // Delete Student
    void deleteStudent(Long id);
}