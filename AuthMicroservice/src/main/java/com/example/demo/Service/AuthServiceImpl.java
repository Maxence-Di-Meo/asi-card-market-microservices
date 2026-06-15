package com.example.demo.Service;

import com.example.demo.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public Users authenticate(String login, String pwd) {
        String url = "http://localhost:8080/api/users/verify";
        Users user = new Users();
        user.setLogin(login);
        user.setPwd(pwd);
        try {
            ResponseEntity<Users> response = restTemplate.postForEntity(url, user, Users.class);
            return response.getBody();
        } catch (Exception e) {
            return null;
        }
    }
}
