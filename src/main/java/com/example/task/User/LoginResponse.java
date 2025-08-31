package com.example.task.User;



public class LoginResponse {
    private UserDTO user;
    private String token;
    private String tokenType = "Bearer";
    
    // Constructors
    public LoginResponse() {}
    
    public LoginResponse(UserDTO user, String token) {
        this.user = user;
        this.token = token;
    }
    
    // Getters and setters
    public UserDTO getUser() { return user; }
    public void setUser(UserDTO user) { this.user = user; }
    
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }
}