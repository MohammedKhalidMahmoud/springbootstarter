package com.example.task.User;

public class UserDTO {
    private String name;
    private String email;
    private Long id;

    public UserDTO(Long id,String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;

    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Long getId() {
        return id;
    }

}
