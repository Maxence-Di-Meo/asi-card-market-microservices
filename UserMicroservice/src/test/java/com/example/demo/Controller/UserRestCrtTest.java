package com.example.demo.Controller;

import com.example.demo.DTO.UserDTO;
import com.example.demo.Service.UserService;
import com.example.demo.Service.UserServiceImpl;
import com.example.demo.model.Users;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserRestCrtTest {

    @Mock
    private UserService userService;

    @Mock
    private UserServiceImpl userServiceImpl;

    @InjectMocks
    private UserRestCrt userRestCrt;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllUsers() {
        List<UserDTO> userList = new ArrayList<>();
        userList.add(new UserDTO());

        when(userService.getAllUsers()).thenReturn(userList);

        ResponseEntity<List<UserDTO>> response = userRestCrt.getAllUsers();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    public void testGetUserById() {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1);

        when(userService.getUser(1)).thenReturn(userDTO);

        ResponseEntity<UserDTO> response = userRestCrt.getUserById(1);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getId());
    }

    @Test
    public void testDeleteUser() {
        doNothing().when(userService).deleteUser(1);

        ResponseEntity<?> response = userRestCrt.deleteUser(1);

        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    public void testAddCardToUser() {
        UserRestCrt.AddCardRequest request = new UserRestCrt.AddCardRequest();
        request.setUserId(1);
        request.setCardId(2);

        doNothing().when(userService).addCardToUser(1, 2);

        ResponseEntity<String> response = userRestCrt.addCardToUser(request);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Card added to user successfully", response.getBody());
    }

    @Test
    public void testUpdateUser() {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1);

        when(userService.updateUser(1, userDTO)).thenReturn(userDTO);

        ResponseEntity<UserDTO> response = userRestCrt.updateUser(1, userDTO);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getId());
    }

    @Test
    public void testRegisterUser() {
        Users user = new Users();
        user.setId(1);

        when(userService.registerUser(user)).thenReturn(user);

        ResponseEntity<Users> response = userRestCrt.registerUser(user);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getId());
    }

    @Test
    public void testVerifyUser() {
        Users user = new Users();
        user.setLogin("test");
        user.setPwd("pwd");

        Users foundUser = new Users();
        foundUser.setLogin("test");
        foundUser.setPwd("pwd");
        foundUser.setId(1);
        foundUser.setAccount(500);
        foundUser.setCardList(Collections.emptyList());

        when(userService.findByLogin("test")).thenReturn(foundUser);

        Map<String, String> responseMap = new HashMap<>();
        String token = Jwts.builder()
                .setSubject(user.getLogin())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 864_000_000))
                .signWith(SignatureAlgorithm.HS256, "dev_jwt_secret_change_me")
                .compact();

        responseMap.put("token", token);
        responseMap.put("username", foundUser.getLogin());
        responseMap.put("wallet", String.valueOf(foundUser.getAccount()));
        responseMap.put("id", String.valueOf(foundUser.getId()));
        responseMap.put("cardList", String.valueOf(foundUser.getCardList()));

        ResponseEntity<Map<String, String>> response = userRestCrt.verifyUser(user);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(responseMap.get("username"), response.getBody().get("username"));
    }
}
