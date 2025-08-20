package com.example.task.User;

public interface IUserService {
    public User login(String username, String password);
    public void signup(String username, String password, String email);
//    public void logout();

    // change info methods
//    public void changePassword(String oldPassword, String newPassword);
//    public void changeEmail(String email, String newEmail);
//    public void changeName(String name, String newName);

}
