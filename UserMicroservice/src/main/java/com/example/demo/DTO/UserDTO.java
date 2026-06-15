package com.example.demo.DTO;

import java.util.List;

public class UserDTO {

    private Integer id;
    private String login;
    private String pwd;
    private int account;
    private String lastName;
    private String surName;
    private String email;
    private List<Integer> cardList;

    // Constructeurs

    public UserDTO() {
    }

    public UserDTO(int id, String login, String pwd, int account, String lastName, String surName, String email, List<Integer> cardList) {
        this.id = id;
        this.login = login;
        this.pwd = pwd;
        this.account = account;
        this.lastName = lastName;
        this.surName = surName;
        this.email = email;
        this.cardList = cardList;
    }

    // Getters

    public Integer getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getPwd() {
        return pwd;
    }

    public int getAccount() {
        return account;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSurName() {
        return surName;
    }

    public String getEmail() {
        return email;
    }

    public List<Integer> getCardList() {
        return cardList;
    }

    // Setters

    public void setId(Integer id) {
        this.id = id;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public void setAccount(int account) {
        this.account = account;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCardList(List<Integer> cardList) {
        this.cardList = cardList;
    }
}
