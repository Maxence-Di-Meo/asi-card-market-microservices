package com.example.demo.Service;

import com.example.demo.model.Users;

public interface AuthService {
    Users authenticate(String login, String pwd);
}
