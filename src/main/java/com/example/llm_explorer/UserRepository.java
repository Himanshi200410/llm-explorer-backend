package com.example.llm_explorer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // This is a custom method Spring Data JPA will automatically implement for us.
    // It's used to find a user by their email during the login process.
    Optional<User> findByEmail(String email);
}