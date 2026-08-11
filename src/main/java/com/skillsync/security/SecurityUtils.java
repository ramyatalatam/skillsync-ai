package com.skillsync.security;

import com.skillsync.entity.User;
import com.skillsync.exception.AccessDeniedException;
import com.skillsync.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class SecurityUtils {

    private final UserRepository userRepository;

    public SecurityUtils(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String getCurrentUserEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getPrincipal())) {
            return null;
        }
        return authentication.getName();
    }

    public Optional<User> getCurrentUser() {
        String email = getCurrentUserEmail();
        if (email == null) {
            return Optional.empty();
        }
        return userRepository.findByEmail(email);
    }

    public void verifyOwnershipOrAdmin(Long requestedUserId) {
        if (requestedUserId == null) {
            return;
        }
        User currentUser = getCurrentUser()
                .orElseThrow(() -> new AccessDeniedException("User authentication required"));

        boolean isAdmin = currentUser.getRole() != null &&
                "ADMIN".equalsIgnoreCase(currentUser.getRole().getName());

        if (!isAdmin && !currentUser.getId().equals(requestedUserId)) {
            throw new AccessDeniedException("Access denied: You are not authorized to access or modify resources belonging to another user.");
        }
    }
}
