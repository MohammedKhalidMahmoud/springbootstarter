package com.example.task.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.task.API.ApiResponse;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService  {
    UserRepo userRepo;

    @Autowired
    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    public List<UserDTO> getUsers() {
        return userRepo.findAll().stream()
                .map(user -> new UserDTO( user.getId(), user.getName(), user.getEmail()))
                .collect(Collectors.toList());
    }

    public Optional<UserDTO> getUserById(Long id) {
        return userRepo.findById(id).map(user -> new UserDTO( user.getId(),user.getName(), user.getEmail()));
    }


    public ApiResponse<UserDTO> login(String email, String password) {
    Optional<User> userOptional = userRepo.findByEmailAndPassword(email, password);
    
    if (userOptional.isPresent()) {
        User user = userOptional.get();
        UserDTO userDTO = new UserDTO(user.getId(), user.getName(), user.getEmail());
        return ApiResponse.success("Login successful", userDTO);
    } else {
        return ApiResponse.error("Invalid email or password", "INVALID_CREDENTIALS");
    }
}


    public User signup(String name, String email, String password) {
         if (userRepo.findByEmail(email).isPresent()) {
            throw new RuntimeException("User with this email already exists");
        }
        
        // Create new user
        User user = new User();
        user.setName(name);
        user.setPassword(password); // In real app, encrypt the password!
        user.setEmail(email);
        
        return userRepo.save(user);
    }
}




