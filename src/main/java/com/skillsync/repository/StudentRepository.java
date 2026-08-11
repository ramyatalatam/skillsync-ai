package com.skillsync.repository;

import com.skillsync.entity.Student;
import com.skillsync.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student profile by User
    Optional<Student> findByUser(User user);

    // Find student by phone number
    Optional<Student> findByPhone(String phone);

    // Check if phone already exists
    boolean existsByPhone(String phone);
}