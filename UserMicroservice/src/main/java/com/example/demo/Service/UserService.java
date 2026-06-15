package com.example.demo.Service;

import com.example.demo.DTO.UserDTO;
//import com.example.demo.model.Card;
import com.example.demo.model.Card;
import com.example.demo.model.Users;

import java.util.List;

public interface UserService {
    UserDTO getUser(Integer id);
    List<UserDTO> getAllUsers();
    UserDTO updateUser(UserDTO user);
    Users findByLogin(String login);
    Users findByEmail(String email);
    //List<Card> findCardsByUserId(int userId);
    void addCardToUser(Users user, Card card);
    void deleteUser(Integer id);
    void removeCardFromUser(Integer cardId, Integer userId);
    void save(Users users);
    Users registerUser(Users user);  // New method
    void addCardToUser(Integer userId, Integer cardId);
    UserDTO updateUser(Integer id, UserDTO userDTO);
}
