package com.example.task.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

     // Define the custom query method
    Optional<User> findByEmailAndPassword(String email, String password);
    
    // Also add this for signup validation
    Optional<User> findByEmail(String email);
    
}






