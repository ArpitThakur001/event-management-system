package com.eventmanagement.service;

import com.eventmanagement.model.User;
import com.eventmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for User entity
 * Handles all business logic related to users
 */
@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;

    /**
     * Register a new user
     * @param user the user to register
     * @return the registered user
     * @throws RuntimeException if email already exists
     */
    public User registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists: " + user.getEmail());
        }
        user.setRole("USER");
        return userRepository.save(user);
    }

    /**
     * Authenticate user login
     * @param email the user's email
     * @param password the user's password
     * @return Optional containing the user if credentials are valid
     */
    public Optional<User> loginUser(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }

    /**
     * Get user by ID
     * @param userId the user id
     * @return Optional containing the user
     */
    public Optional<User> getUserById(Long userId) {
        return userRepository.findById(userId);
    }

    /**
     * Get user by email
     * @param email the email
     * @return Optional containing the user
     */
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Get all users
     * @return list of all users
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Get all admin users
     * @return list of admin users
     */
    public List<User> getAllAdmins() {
        return userRepository.findByRole("ADMIN");
    }

    /**
     * Get all regular users
     * @return list of regular users
     */
    public List<User> getAllRegularUsers() {
        return userRepository.findByRole("USER");
    }

    /**
     * Update user information
     * @param userId the user id
     * @param user the updated user data
     * @return the updated user
     */
    public User updateUser(Long userId, User user) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        if (user.getName() != null) {
            existingUser.setName(user.getName());
        }
        if (user.getPhone() != null) {
            existingUser.setPhone(user.getPhone());
        }
        if (user.getAddress() != null) {
            existingUser.setAddress(user.getAddress());
        }

        return userRepository.save(existingUser);
    }

    /**
     * Change user password
     * @param userId the user id
     * @param oldPassword the old password
     * @param newPassword the new password
     * @return the updated user
     */
    public User changePassword(Long userId, String oldPassword, String newPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        if (!user.getPassword().equals(oldPassword)) {
            throw new RuntimeException("Old password is incorrect");
        }

        user.setPassword(newPassword);
        return userRepository.save(user);
    }

    /**
     * Delete a user
     * @param userId the user id
     */
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        userRepository.delete(user);
    }

    /**
     * Promote user to admin
     * @param userId the user id
     * @return the updated user
     */
    public User promoteToAdmin(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        user.setRole("ADMIN");
        return userRepository.save(user);
    }

    /**
     * Check if user is admin
     * @param userId the user id
     * @return true if user is admin
     */
    public boolean isAdmin(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.map(u -> "ADMIN".equals(u.getRole())).orElse(false);
    }
}
