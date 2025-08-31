package com.example.task.User;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.task.API.ApiResponse;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/user")
public class UserController {
    UserService userService;
    UserDTO userDTO;
    public UserController(UserService userService) { // to inject the service inside the controller
        this.userService = userService;
    }
    @GetMapping()
    public List<UserDTO> returnUsers() {
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    public Optional<UserDTO> returnUserDetails(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<?>> signup(@RequestBody User user) {
        try {
            User createdUser = userService.signup(user.getName(), user.getEmail(), user.getPassword());
            UserDTO userDTO = new UserDTO(createdUser.getId(), createdUser.getName(), createdUser.getEmail());
            
            ApiResponse<UserDTO> response = ApiResponse.success(
                "User registered successfully", 
                userDTO
            );
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            ApiResponse<?> response = ApiResponse.error(
                e.getMessage(), 
                "USER_ALREADY_EXISTS"
            );
            return ResponseEntity.badRequest().body(response);
        }
}

@PostMapping("/login")
public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody User user) {
    ApiResponse<LoginResponse> response = userService.login(
        user.getEmail(), 
        user.getPassword()
    );
    
    if (response.isSuccess()) {
        return ResponseEntity.ok(response);
    } else {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}
}
