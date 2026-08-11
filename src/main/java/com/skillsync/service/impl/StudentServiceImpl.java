package com.skillsync.service.impl;

import com.skillsync.entity.Student;
import com.skillsync.repository.StudentRepository;
import com.skillsync.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student saveStudent(Student student) {

        if (student.getPhone() != null &&
                studentRepository.existsByPhone(student.getPhone())) {

            throw new RuntimeException("Phone number already exists");
        }

        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id : " + id));

        existingStudent.setBranch(student.getBranch());
        existingStudent.setCollege(student.getCollege());
        existingStudent.setYear(student.getYear());
        existingStudent.setPhone(student.getPhone());
        existingStudent.setUser(student.getUser());

        return studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id : " + id));

        studentRepository.delete(student);
    }
}