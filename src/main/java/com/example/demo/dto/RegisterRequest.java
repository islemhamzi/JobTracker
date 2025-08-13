package com.example.demo.dto;


import com.example.demo.model.Role;

public class RegisterRequest {
    private String email;
    private String password;
    private Role role;

    // Getters and setters (or use Lombok @Data for brevity)

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
