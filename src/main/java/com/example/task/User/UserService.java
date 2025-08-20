package com.example.task.User;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService  {
    UserRepo userRepo;
    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }
    public void getUsers() {
        userRepo.findAll();
    }


    public void login(String email, String password) {}


    public void signup(String username, String password, String email) {

    }
}




