package com.example.demo.model;

public class AuthResponse {
    private Users user;
    private String token;

    // Constructeurs, getters et setters

    public AuthResponse(Users user, String token) {
        this.user = user;
        this.token = token;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
