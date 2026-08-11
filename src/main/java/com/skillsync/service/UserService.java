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

    List<UserResponse> getAllUsers();

    Optional<UserResponse> getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}