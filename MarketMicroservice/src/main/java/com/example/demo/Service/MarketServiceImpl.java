package com.example.demo.Service;

//import com.example.demo.Repository.UserRepository;
//import com.example.demo.Repository.CardRepository;
import com.example.demo.DTO.UserDTO;
import com.example.demo.DTO.CardDTO;
import com.example.demo.model.Users;
import com.example.demo.model.Card;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class MarketServiceImpl {

//    @Autowired
//    private CardRepository cardRepository;

//    @Autowired
//    private UserRepository userRepository;

//    @Autowired
//   private UserService userService;


    public void sellCard(Integer userId, Integer cardId, int price) {

        // Vérifier que l'utilisateur et la carte existent dans la base de données
        RestTemplate restTemplate_user = new RestTemplate();

        //Construire les en-têtes de la requête
        HttpHeaders headers_user = new HttpHeaders();
        headers_user.setContentType(MediaType.APPLICATION_JSON);

        String apiURL = "http://localhost:8084/api/users/" + userId;
        try {
            //Envoyer la requête GET pour récupérer l'id de l'utilisateur
            ResponseEntity<Users> responseEntity = restTemplate_user.exchange(apiURL, HttpMethod.GET, null, Users.class);

            //Vérifier si l'utilisateur a été trouvée
            if (responseEntity.getStatusCode() == HttpStatus.OK) {
                //Extraire l'utilisateur de la réponse
                Users user = responseEntity.getBody();

                System.out.println("L'utilisateur à été trouvé");
                RestTemplate restTemplate_card = new RestTemplate();

                // Construire les en-têtes de la requête
                HttpHeaders headers_card = new HttpHeaders();
                headers_card.setContentType(MediaType.APPLICATION_JSON);

                // URL de l'API pour trouver la carte par son ID
                String apiUrl = "http://localhost:8081/api/users/findCard/" + cardId;

                try {
                    // Envoyer la requête GET pour récupérer la carte par son ID
                    ResponseEntity<Card> responseEntity_card = restTemplate_card.exchange(apiUrl, HttpMethod.GET, null, Card.class);

                    // Vérifier si la carte a été trouvée
                    if (responseEntity_card.getStatusCode() == HttpStatus.OK) {
                        // Extraire la carte de la réponse
                        Card dbCard = responseEntity_card.getBody();
                        System.out.println("La carte a été trouvée.");
                        if (dbCard.getUser_Id() == user.getId()) {
                            // Ajouter le prix de la vente au solde de l'utilisateur
                            RestTemplate restTemplate_sellcard = new RestTemplate();

                            // Construire les en-têtes de la requête
                            HttpHeaders headers_sellcard = new HttpHeaders();
                            headers_sellcard.setContentType(MediaType.APPLICATION_JSON);

                            UserDTO userDTO = new UserDTO();
                            userDTO.setAccount(userDTO.getAccount() + price);
                            List<Integer> cardList = userDTO.getCardList();
                            // Suppression de la carte de la liste
                            cardList.remove(dbCard.getId());

                            // Mise à jour de la liste des cartes dans userDTO
                            userDTO.setCardList(cardList);

                            // Créer l'entité HTTP avec les en-têtes et le corps de la requête
                            HttpEntity<UserDTO> requestEntity = new HttpEntity<>(userDTO, headers_sellcard);

                            try {
                                // Envoyer la requête PUT pour mettre à jour l'utilisateur
                                ResponseEntity<UserDTO> responseEntity_sellcard = restTemplate_sellcard.exchange(apiUrl, HttpMethod.PUT, requestEntity, UserDTO.class);

                                // Vérifier si la mise à jour a été réussie
                                if (responseEntity_sellcard.getStatusCode() == HttpStatus.OK) {
                                    System.out.println("L'argent a été ajouté à l'utilisateur.");

                                } else {
                                    System.out.println("La carte n'a pas été supprimée de l'utilisateur.");
                                }
                                RestTemplate restTemplate_soldcard = new RestTemplate();

                                // Construire les en-têtes de la requête
                                HttpHeaders headers_soldcard = new HttpHeaders();
                                headers_soldcard.setContentType(MediaType.APPLICATION_JSON);

                                CardDTO cardDTO = new CardDTO();
                                cardDTO.setPrice(price);
                                cardDTO.setUser_id(0);

                                // Créer l'entité HTTP avec les en-têtes et le corps de la requête
                                HttpEntity<UserDTO> requestEntity_soldcard = new HttpEntity<>(userDTO, headers_soldcard);

                                try {
                                    // Envoyer la requête PUT pour mettre à jour l'utilisateur
                                    ResponseEntity<CardDTO> responseEntity_soldcard = restTemplate_soldcard.exchange(apiUrl, HttpMethod.PUT, requestEntity, CardDTO.class);

                                    // Vérifier si la mise à jour a été réussie
                                    if (responseEntity_soldcard.getStatusCode() == HttpStatus.OK) {
                                        System.out.println("La carte à été mise en vente avec succes.");

                                    } else {
                                        System.out.println("La carte n'a pas été mise en vente.");
                                    }
                                } catch (Exception e) {
                                    System.out.println("Erreur lors de l'appel de la base de données");
                                    e.printStackTrace();

                                }
                            } catch (Exception e) {
                                System.out.println("Erreur lors de l'appel de la base de données");
                                e.printStackTrace();

                            }
                        } else {
                            System.out.println("L'utilisateur n'existe pas");
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Erreur lors de l'appel de la base de données");
                    e.printStackTrace();
                }
            }

            {

                // Vérifier que l'utilisateur et la carte existent dans la base de données
                RestTemplate restTemplate_userupdate = new RestTemplate();

                //Construire les en-têtes de la requête
                HttpHeaders headers_userupdate = new HttpHeaders();
                headers_userupdate.setContentType(MediaType.APPLICATION_JSON);

                String apiURL_update = "http://localhost:8084/api/users/" + userId;
                try {
                    //Envoyer la requête GET pour récupérer l'id de l'utilisateur
                    ResponseEntity<Users> responseEntity_userupdate = restTemplate_userupdate.exchange(apiURL_update, HttpMethod.GET, null, Users.class);

                    //Vérifier si l'utilisateur a été trouvée
                    if (responseEntity_userupdate.getStatusCode() == HttpStatus.OK) {
                        //Extraire l'utilisateur de la réponse
                        Users user = responseEntity_userupdate.getBody();

                        System.out.println("L'utilisateur à été trouvé");
                        RestTemplate restTemplate_card = new RestTemplate();

                        // Construire les en-têtes de la requête
                        HttpHeaders headers_card = new HttpHeaders();
                        headers_card.setContentType(MediaType.APPLICATION_JSON);

                        // URL de l'API pour trouver la carte par son ID
                        String apiUrl = "http://localhost:8081/api/users/findCard/" + cardId;

                        try {
                            // Envoyer la requête GET pour récupérer la carte par son ID
                            ResponseEntity<Card> responseEntity_card = restTemplate_card.exchange(apiUrl, HttpMethod.GET, null, Card.class);

                            // Vérifier si la carte a été trouvée
                            if (responseEntity_card.getStatusCode() == HttpStatus.OK) {
                                // Extraire la carte de la réponse
                                Card dbCard = responseEntity_card.getBody();
                                System.out.println("La carte a été trouvée.");
                                if (dbCard.getUser_Id() == user.getId()) {
                                    // Ajouter le prix de la vente au solde de l'utilisateur
                                    RestTemplate restTemplate_sellcard = new RestTemplate();

                                    // Construire les en-têtes de la requête
                                    HttpHeaders headers_sellcard = new HttpHeaders();
                                    headers_sellcard.setContentType(MediaType.APPLICATION_JSON);

                                    UserDTO userDTO = new UserDTO();
                                    userDTO.setAccount(userDTO.getAccount() + dbCard.getPrice());
                                    List<Integer> cardList = userDTO.getCardList();
                                    // Suppression de la carte de la liste
                                    cardList.remove(dbCard.getId());

                                    // Mise à jour de la liste des cartes dans userDTO
                                    userDTO.setCardList(cardList);

                                    // Créer l'entité HTTP avec les en-têtes et le corps de la requête
                                    HttpEntity<UserDTO> requestEntity = new HttpEntity<>(userDTO, headers_sellcard);

                                    try {
                                        // Envoyer la requête PUT pour mettre à jour l'utilisateur
                                        ResponseEntity<UserDTO> responseEntity_sellcard = restTemplate_sellcard.exchange(apiUrl, HttpMethod.PUT, requestEntity, UserDTO.class);

                                        // Vérifier si la mise à jour a été réussie
                                        if (responseEntity_sellcard.getStatusCode() == HttpStatus.OK) {
                                            System.out.println("L'argent a été ajouté à l'utilisateur.");

                                        } else {
                                            System.out.println("La carte n'a pas été supprimée de l'utilisateur.");
                                        }
                                        RestTemplate restTemplate_soldcard = new RestTemplate();

                                        // Construire les en-têtes de la requête
                                        HttpHeaders headers_soldcard = new HttpHeaders();
                                        headers_soldcard.setContentType(MediaType.APPLICATION_JSON);

                                        CardDTO cardDTO = new CardDTO();
                                        cardDTO.setUser_id(0);

                                        // Créer l'entité HTTP avec les en-têtes et le corps de la requête
                                        HttpEntity<UserDTO> requestEntity_soldcard = new HttpEntity<>(userDTO, headers_soldcard);

                                        try {
                                            // Envoyer la requête PUT pour mettre à jour l'utilisateur
                                            ResponseEntity<CardDTO> responseEntity_soldcard = restTemplate_soldcard.exchange(apiUrl, HttpMethod.PUT, requestEntity, CardDTO.class);

                                            // Vérifier si la mise à jour a été réussie
                                            if (responseEntity_soldcard.getStatusCode() == HttpStatus.OK) {
                                                System.out.println("La carte à été mise en vente avec succes.");

                                            } else {
                                                System.out.println("La carte n'a pas été mise en vente.");
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Erreur lors de l'appel de la base de données");
                                            e.printStackTrace();

                                        }
                                    } catch (Exception e) {
                                        System.out.println("Erreur lors de l'appel de la base de données");
                                        e.printStackTrace();

                                    }
                                } else {
                                    System.out.println("L'utilisateur n'existe pas");
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Erreur lors de l'appel de la base de données");
                            e.printStackTrace();
                        }
                    }
                }catch (Exception e) {
                System.out.println("Erreur lors de l'appel de la base de données");
                e.printStackTrace();
            }
        }
    }catch (Exception e) {
            System.out.println("Erreur lors de l'appel de la base de données");
            e.printStackTrace();
        }
    }


public void buyCard(Integer cardId, Integer userId) {
    // Vérifier que l'utilisateur et la carte existent dans la base de données
    RestTemplate restTemplate_user = new RestTemplate();

    //Construire les en-têtes de la requête
    HttpHeaders headers_user = new HttpHeaders();
    headers_user.setContentType(MediaType.APPLICATION_JSON);

    String apiURL = "http://localhost:8084/api/users/" + userId;
    try {
        //Envoyer la requête GET pour récupérer l'id de l'utilisateur
        ResponseEntity<Users> responseEntity = restTemplate_user.exchange(apiURL, HttpMethod.GET, null, Users.class);

        //Vérifier si l'utilisateur a été trouvée
        if (responseEntity.getStatusCode() == HttpStatus.OK) {
            //Extraire l'utilisateur de la réponse
            Users user = responseEntity.getBody();

            System.out.println("L'utilisateur à été trouvé");
            RestTemplate restTemplate_card = new RestTemplate();

            // Construire les en-têtes de la requête
            HttpHeaders headers_card = new HttpHeaders();
            headers_card.setContentType(MediaType.APPLICATION_JSON);

            // URL de l'API pour trouver la carte par son ID
            String apiUrl = "http://localhost:8081/api/users/findCard/" + cardId;

            try {
                // Envoyer la requête GET pour récupérer la carte par son ID
                ResponseEntity<Card> responseEntity_card = restTemplate_card.exchange(apiUrl, HttpMethod.GET, null, Card.class);

                // Vérifier si la carte a été trouvée
                if (responseEntity_card.getStatusCode() == HttpStatus.OK) {
                    // Extraire la carte de la réponse
                    Card dbCard = responseEntity_card.getBody();
                    System.out.println("La carte a été trouvée.");
                    if (dbCard.getPrice() <= user.getAccount()) {
                        // Ajouter le prix de la vente au solde de l'utilisateur
                        RestTemplate restTemplate_buyuser = new RestTemplate();

                        // Construire les en-têtes de la requête
                        HttpHeaders headers_buyuser = new HttpHeaders();
                        headers_buyuser.setContentType(MediaType.APPLICATION_JSON);

                        UserDTO userDTO = new UserDTO();
                        userDTO.setAccount(userDTO.getAccount() - dbCard.getPrice());
                        List<Integer> cardList = userDTO.getCardList();
                        // Suppression de la carte de la liste
                        cardList.add(dbCard.getId());

                        // Mise à jour de la liste des cartes dans userDTO
                        userDTO.setCardList(cardList);

                        // Créer l'entité HTTP avec les en-têtes et le corps de la requête
                        HttpEntity<UserDTO> requestEntity = new HttpEntity<>(userDTO, headers_buyuser);

                        try {
                            // Envoyer la requête PUT pour mettre à jour l'utilisateur
                            ResponseEntity<UserDTO> responseEntity_sellcard = restTemplate_buyuser.exchange(apiUrl, HttpMethod.PUT, requestEntity, UserDTO.class);

                            // Vérifier si la mise à jour a été réussie
                            if (responseEntity_sellcard.getStatusCode() == HttpStatus.OK) {
                                System.out.println("L'utilisateur à acheter la carte");

                            } else {
                                System.out.println("L'utilisateur n'a pas réussi a acheter la carte'");
                            }
                            RestTemplate restTemplate_buycard = new RestTemplate();

                            // Construire les en-têtes de la requête
                            HttpHeaders headers_buycard = new HttpHeaders();
                            headers_buycard.setContentType(MediaType.APPLICATION_JSON);

                            CardDTO cardDTO = new CardDTO();
                            cardDTO.setUser_id(userDTO.getId());

                            // Créer l'entité HTTP avec les en-têtes et le corps de la requête
                            HttpEntity<CardDTO> requestEntity_buycard = new HttpEntity<>(cardDTO, headers_buycard);

                            try {
                                // Envoyer la requête PUT pour mettre à jour l'utilisateur
                                ResponseEntity<CardDTO> responseEntity_buycard = restTemplate_buycard.exchange(apiUrl, HttpMethod.PUT, requestEntity, CardDTO.class);

                                // Vérifier si la mise à jour a été réussie
                                if (responseEntity_buycard.getStatusCode() == HttpStatus.OK) {
                                    System.out.println("La carte à été acheter avec succes.");

                                } else {
                                    System.out.println("La carte n'a pas été acheter correcteme,t.");
                                }
                            } catch (Exception e) {
                                System.out.println("Erreur lors de l'appel de la base de données");
                                e.printStackTrace();

                            }
                        } catch (Exception e) {
                            System.out.println("Erreur lors de l'appel de la base de données");
                            e.printStackTrace();

                        }
                    } else {
                        System.out.println("L'utilisateur n'existe pas");
                    }
                }
            } catch (Exception e) {
                System.out.println("Erreur lors de l'appel de la base de données");
                e.printStackTrace();
            }
        }
    }catch (Exception e) {
        System.out.println("Erreur lors de l'appel de la base de données");
        e.printStackTrace();
    }
}
}