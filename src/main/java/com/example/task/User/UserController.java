package com.example.task.User;

import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {
    UserService userService;

    public UserController(UserService userService) { // to inject the service inside the controller
        this.userService = userService;
    }
    @GetMapping()
    public void returnUsersDetails() {
        userService.getUsers();
    }

    @GetMapping("/id")
    public void returnUserDetails() {

    }

    @PostMapping("/signup")
    public User signup(@RequestBody User user) {
        return user;
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return user;
    }
}
