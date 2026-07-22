package com.skillsync.service;

import com.skillsync.dto.LoginRequest;
import com.skillsync.dto.LoginResponse;
import com.skillsync.dto.RegisterRequest;
import com.skillsync.dto.UserResponse;
import com.skillsync.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    List<User> getAllUsers();

    Optional<User> getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

}