package com.eventmanagement.repository;

import com.eventmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for User entity
 * Provides database access methods for User
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find a user by email address
     * @param email the email to search for
     * @return Optional containing the user if found
     */
    Optional<User> findByEmail(String email);

    /**
     * Check if user exists by email
     * @param email the email to check
     * @return true if user exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Find a user by email and password (for login)
     * @param email the email
     * @param password the password
     * @return Optional containing the user if credentials match
     */
    Optional<User> findByEmailAndPassword(String email, String password);

    /**
     * Find all users with a specific role
     * @param role the role to search for
     * @return list of users with the specified role
     */
    java.util.List<User> findByRole(String role);
}
