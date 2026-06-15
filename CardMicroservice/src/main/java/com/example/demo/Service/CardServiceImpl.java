package com.example.demo.Service;

import com.example.demo.DTO.CardDTO;
import com.example.demo.Repository.CardRepository;
import com.example.demo.model.Card;
import com.example.demo.model.LlmReq;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class CardServiceImpl{

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private RestTemplate restTemplate;


    public List<CardDTO> getAllCards() {
        List<Card> cards = cardRepository.findAll();
        List<CardDTO> cardDTOS = new ArrayList<>();
        for (Card card : cards) {
            CardDTO cardDTO = new CardDTO();
            cardDTO.setId(card.getId());
            cardDTO.setName(card.getName());
            cardDTO.setDescription(card.getDescription());
            cardDTO.setFamily(card.getFamily());
            cardDTO.setAffinity(card.getAffinity());
            cardDTO.setImgUrl(card.getImgUrl());
            cardDTO.setSmallImgUrl(card.getSmallImgUrl());
            cardDTO.setEnergy(card.getEnergy());
            cardDTO.setHp(card.getHp());
            cardDTO.setDefence(card.getDefence());
            cardDTO.setAttack(card.getAttack());
            cardDTO.setPrice(card.getPrice());
            cardDTO.setUser_id(card.getUser_Id());
            cardDTOS.add(cardDTO);
        }
        return cardDTOS;
    }

    public CardDTO getCard(Integer id) {
        Card card = cardRepository.findById(id).orElse(null);
        if (card == null) {
            return null;
        }
        CardDTO cardDTO = new CardDTO();
        cardDTO.setId(card.getId());
        cardDTO.setName(card.getName());
        cardDTO.setDescription(card.getDescription());
        cardDTO.setFamily(card.getFamily());
        cardDTO.setAffinity(card.getAffinity());
        cardDTO.setImgUrl(card.getImgUrl());
        cardDTO.setSmallImgUrl(card.getSmallImgUrl());
        cardDTO.setEnergy(card.getEnergy());
        cardDTO.setHp(card.getHp());
        cardDTO.setDefence(card.getDefence());
        cardDTO.setAttack(card.getAttack());
        cardDTO.setPrice(card.getPrice());
        cardDTO.setUser_id(card.getUser_Id());
        return cardDTO;
    }


    public CardDTO createCard(CardDTO cardDTO) {
        Card card = cardDTO.toCard();
        Card savedCard = cardRepository.save(card);
        CardDTO savedCardDTO = new CardDTO();
        savedCardDTO.setId(savedCard.getId());
        savedCardDTO.setName(savedCard.getName());
        savedCardDTO.setDescription(savedCard.getDescription());
        savedCardDTO.setFamily(savedCard.getFamily());
        savedCardDTO.setAffinity(savedCard.getAffinity());
        savedCardDTO.setImgUrl(savedCard.getImgUrl());
        savedCardDTO.setSmallImgUrl(savedCard.getSmallImgUrl());
        savedCardDTO.setEnergy(savedCard.getEnergy());
        savedCardDTO.setHp(savedCard.getHp());
        savedCardDTO.setDefence(savedCard.getDefence());
        savedCardDTO.setAttack(savedCard.getAttack());
        savedCardDTO.setPrice(savedCard.getPrice());
        return savedCardDTO;
    }


    public void deleteCard(Integer id) {
        cardRepository.deleteById(id);
    }


    public CardDTO updateCard(Integer id, CardDTO cardDTO) {
        Card card = cardRepository.findById(id).orElse(null);
        if (card == null) {
            return null;
        }
        card.setName(cardDTO.getName());
        card.setDescription(cardDTO.getDescription());
        card.setFamily(cardDTO.getFamily());
        card.setAffinity(cardDTO.getAffinity());
        card.setImgUrl(cardDTO.getImgUrl());
        card.setSmallImgUrl(cardDTO.getSmallImgUrl());
        card.setEnergy(cardDTO.getEnergy());
        card.setHp(cardDTO.getHp());
        card.setDefence(cardDTO.getDefence());
        card.setAttack(cardDTO.getAttack());
        card.setPrice(cardDTO.getPrice());
        Card savedCard = cardRepository.save(card);
        CardDTO savedCardDTO = new CardDTO();
        savedCardDTO.setId(savedCard.getId());
        savedCardDTO.setName(savedCard.getName());
        savedCardDTO.setDescription(savedCard.getDescription());
        savedCardDTO.setFamily(savedCard.getFamily());
        savedCardDTO.setAffinity(savedCard.getAffinity());
        savedCardDTO.setImgUrl(savedCard.getImgUrl());
        savedCardDTO.setSmallImgUrl(savedCard.getSmallImgUrl());
        savedCardDTO.setEnergy(savedCard.getEnergy());
        savedCardDTO.setHp(savedCard.getHp());
        savedCardDTO.setDefence(savedCard.getDefence());
        savedCardDTO.setAttack(savedCard.getAttack());
        savedCardDTO.setPrice(savedCard.getPrice());
        return savedCardDTO;
    }
    /*
    public List<Card> getRandomCards(int count) {
        List<Card> allCards = cardRepository.findAllByUserId(0);
        List<Card> randomCards = new ArrayList<>();
        for (int i = 0; i < count && !allCards.isEmpty(); i++) {
            int randomIndex = (int) (Math.random() * allCards.size());
            randomCards.add(allCards.remove(randomIndex));
        }
        return randomCards;
    }

     */

    public void save(Card card) {
        System.out.println("Saving Card");
        cardRepository.save(card);
    }

    public Card findCard(Integer cardId) {
        Card dbCard = cardRepository.findById(cardId).orElseThrow(() -> new RuntimeException("Carte non trouvée"));
        return dbCard;
    }

    public void generateImage(LlmReq prompt) {
        // Créer un objet RestTemplate
        RestTemplate restTemplate = new RestTemplate();
        System.out.println("Le prompt est : " + prompt);

        // Construire les en-têtes de la requête
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "623de799-91e4-42e3-aa41-d7360e6b9281");
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Construire la requête HTTP POST avec le corps
        HttpEntity<LlmReq> requestEntity = new HttpEntity<>(prompt, headers);

        // URL de l'API
        String apiUrl = "http://tp.cpe.fr:8088/img-service/fake/prompt/req";

        try {
            // Envoyer la requête et obtenir la réponse
            ResponseEntity<String> responseEntity = restTemplate.exchange(apiUrl, HttpMethod.POST, requestEntity, String.class);

            // Obtenir le code de statut et le corps de la réponse
            String responseBody = responseEntity.getBody();

            System.out.println("Pas d'erreur");
            System.out.println("Response body: " + responseBody);

            // Attendre 1 minute avant d'appeler GetImage
            Thread.sleep(30000); // 10000 millisecondes = 10 sec pour attendre que l'api charge l'image
            GetImage(responseBody);

        } catch (Exception e) {
            System.out.println("Erreur");
            e.printStackTrace();
        }
    }

    public String GetImage(String key) {
        // Créer un objet RestTemplate
        RestTemplate restTemplate = new RestTemplate();
        System.out.println("La cle est : " + key);

        // Construire les en-têtes de la requête
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "623de799-91e4-42e3-aa41-d7360e6b9281");
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> requestEntity = new HttpEntity<>(headers);

        // URL de l'API sans espace
        String apiUrl = "http://tp.cpe.fr:8088/img-service/prompt/req/api/" + key;

        try {
            // Envoyer la requête et obtenir la réponse
            ResponseEntity<String> responseEntity = restTemplate.exchange(apiUrl, HttpMethod.GET, requestEntity, String.class);

            // Obtenir le code de statut et le corps de la réponse
            String responseBody = responseEntity.getBody();


            String[] parts = responseBody.split(",", 6);
            String urlJson = parts[2];

            String[] part = urlJson.split(":", 2);
            String URL = part[1];

            System.out.println(URL);

            return URL;



        } catch (Exception e) {
            System.out.println("Erreur");
            e.printStackTrace();
        }
        return "null";
    }

    /*
    public long countCardsWithUserIdZero() {
        return cardRepository.countByUser_id(0);
    }
     */
}