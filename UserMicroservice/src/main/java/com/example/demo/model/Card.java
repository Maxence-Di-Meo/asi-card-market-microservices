package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
//@Table(name = "Card")
public class Card {

    private Integer id;

    private String name;
    private String description;
    private String family;
    private String affinity;
    private String imgUrl;
    private String smallImgUrl;
    private int energy;
    private int hp;
    private int defence;
    private int attack;
    private int price;

    private int user_id;

    public Card() {
        // constructeur sans argument public
    }

    public Card(Integer id, String family, String name, String description, String affinity, String imgUrl, String smallImgUrl, int energy, int hp, int defence, int attack, int price, int user_id) {
        this.id = id;
        this.family = family;
        this.name = name;
        this.description = description;
        this.affinity = affinity;
        this.imgUrl = imgUrl;
        this.smallImgUrl = smallImgUrl;
        this.energy = energy;
        this.hp = hp;
        this.defence = defence;
        this.attack = attack;
        this.price = price;
        this.user_id = user_id;


    }
    public int getUser_Id(){
        return user_id;
    }


    public void setUser_id(int user_id) {
        this.user_id=user_id;
    }

    public Integer getId() {return id; }

    public void setId(Integer id) { this.id = id; }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public void setDescription(String description) { this.description = description;}

    public String getDescription() { return description; }

    public String getAffinity() {
        return affinity;
    }

    public void setAffinity(String affinity) {
        this.affinity = affinity;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getSmallImgUrl() {
        return smallImgUrl;
    }

    public void setSmallImgUrl(String smallImgUrl) {
        this.smallImgUrl = smallImgUrl;
    }

    public Integer getHp() {
        return hp;
    }

    public void setHp(Integer hp) {
        this.hp = hp;
    }

    public Integer getEnergy() {
        return energy;
    }

    public void setEnergy(Integer energy) {
        this.energy = energy;
    }

    public Integer getDefence() {
        return defence;
    }

    public void setDefence(Integer defence) {
        this.defence = defence;
    }

    public Integer getAttack() {
        return attack;
    }

    public void setAttack(Integer attack) {
        this.attack = attack;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Card{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", affinity='" + affinity + '\'' +
                ", imgUrl='" + imgUrl + '\'' +
                ", smallImgUrl='" + smallImgUrl + '\'' +
                ", energy=" + energy +
                ", hp=" + hp +
                ", defence=" + defence +
                ", attack=" + attack +
                ", price=" + price +
                '}';
    }


}
