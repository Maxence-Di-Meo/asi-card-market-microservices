package com.example.demo.DTO;

//import com.example.demo.Service.UserServiceImpl;
import com.example.demo.model.Card;

public class CardDTO {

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

    public Card toCard() {
        Card card = new Card();
        card.setId(this.id);
        card.setName(this.name);
        card.setDescription(this.description);
        card.setFamily(this.family);
        card.setAffinity(this.affinity);
        card.setImgUrl(this.imgUrl);
        card.setSmallImgUrl(this.smallImgUrl);
        card.setEnergy(this.energy);
        card.setHp(this.hp);
        card.setDefence(this.defence);
        card.setAttack(this.attack);
        card.setPrice(this.price);
        card.setUser_id(this.user_id);

        return card;
    }
    // Constructeurs

    public CardDTO() {
    }

    public CardDTO(Integer id, String name, String description, String family, String affinity, String imgUrl, String smallImgUrl, int energy, int hp, int defence, int attack, int price,int user_id) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.family = family;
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

    // Getters
    public int getUser_id(){
        return user_id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getFamily() {
        return family;
    }

    public String getAffinity() {
        return affinity;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public String getSmallImgUrl() {
        return smallImgUrl;
    }

    public int getEnergy() {
        return energy;
    }

    public int getHp() {
        return hp;
    }

    public int getDefence() {
        return defence;
    }

    public int getAttack() {
        return attack;
    }

    public int getPrice() {
        return price;
    }

    // Setters

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public void setAffinity(String affinity) {
        this.affinity = affinity;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setSmallImgUrl(String smallImgUrl) {
        this.smallImgUrl = smallImgUrl;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setDefence(int defence) {
        this.defence = defence;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setPrice(int price) {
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
                ", user_id=" + user_id +
                '}';
    }
}

