package com.example.demo.Service;

import com.example.demo.DTO.UserDTO;
//import com.example.demo.Repository.CardRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.model.Card;
import com.example.demo.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;
   // @Autowired
    //private CardRepository cardRepository;

    private static final String CARD_SERVICE_URL = "http://localhost:8081/api/cards";

    @Override
    public void addCardToUser(Integer userId, Integer cardId) {
        // Récupérer la carte depuis le service Card
        ResponseEntity<Card> response = restTemplate.getForEntity(CARD_SERVICE_URL + "/findCard/" + cardId, Card.class);
        Card card = response.getBody();

        if (card != null) {
            Users user = userRepository.findById(userId).orElse(null);
            if (user != null) {
                user.getCardList().add(cardId);
                userRepository.save(user);

            }
        }
    }


    @Override
    public UserDTO getUser(Integer id) {
        // Trouver l'utilisateur dans la base de données à partir de son ID
        Users dbUsers = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Créer un nouvel objet UserDTO à partir de l'utilisateur trouvé
        UserDTO dbUserDTO = new UserDTO();
        dbUserDTO.setId(dbUsers.getId());
        dbUserDTO.setLogin(dbUsers.getLogin());
        dbUserDTO.setPwd(dbUsers.getPwd());
        dbUserDTO.setAccount(dbUsers.getAccount());
        dbUserDTO.setLastName(dbUsers.getLastName());
        dbUserDTO.setSurName(dbUsers.getSurName());
        dbUserDTO.setEmail(dbUsers.getEmail());
        dbUserDTO.setCardList(dbUsers.getCardList());


        return dbUserDTO;
    }
    public UserDTO updateUser(Integer id, UserDTO userDTO) {
        Users user = userRepository.findById(id).orElse(null);

        if (user == null) {
            // Gérer le cas où l'utilisateur n'est pas trouvé, par exemple en lançant une exception
            throw new RuntimeException("User not found");
        }
        user.setLogin(userDTO.getLogin());
        user.setPwd(userDTO.getPwd());
        user.setAccount(userDTO.getAccount());
        user.setLastName(userDTO.getLastName());
        user.setSurName(userDTO.getSurName());
        user.setEmail(userDTO.getEmail());
        user.setCardList(userDTO.getCardList());

        Users savedUser = userRepository.save(user);

        UserDTO savedUserDTO = new UserDTO();
        savedUserDTO.setId(savedUser.getId());
        savedUserDTO.setLogin(savedUser.getLogin());
        savedUserDTO.setPwd(savedUser.getPwd());
        savedUserDTO.setAccount(savedUser.getAccount());
        savedUserDTO.setLastName(savedUser.getLastName());
        savedUserDTO.setSurName(savedUser.getSurName());
        savedUserDTO.setEmail(savedUser.getEmail());
        savedUserDTO.setCardList(savedUser.getCardList());

        return savedUserDTO;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        // Trouver tous les utilisateurs dans la base de données
        List<Users> dbUsers = userRepository.findAll();

        // Créer une liste d'objets UserDTO à partir des utilisateurs trouvés
        List<UserDTO> dbUsersDTO = new ArrayList<>();
        for (Users users : dbUsers) {
            UserDTO userDTO = new UserDTO();
            userDTO.setId(users.getId());
            userDTO.setLogin(users.getLogin());
            userDTO.setPwd(users.getPwd());
            userDTO.setAccount(users.getAccount());
            userDTO.setLastName(users.getLastName());
            userDTO.setSurName(users.getSurName());
            userDTO.setEmail(users.getEmail());
            userDTO.setCardList(users.getCardList());
            dbUsersDTO.add(userDTO);
        }

        return dbUsersDTO;
    }

    @Override
    public UserDTO updateUser(UserDTO user) {
        // Trouver l'utilisateur dans la base de données à partir de son ID
        Users dbUsers = userRepository.findById(user.getId()).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Mettre à jour les champs de l'utilisateur à partir de UserDTO
        dbUsers.setLogin(user.getLogin());
        dbUsers.setPwd(user.getPwd());
        dbUsers.setAccount(user.getAccount());
        dbUsers.setLastName(user.getLastName());
        dbUsers.setSurName(user.getSurName());
        dbUsers.setEmail(user.getEmail());
        dbUsers.setCardList(user.getCardList());

        // Enregistrer l'utilisateur mis à jour dans la base de données
        Users savedUsers = userRepository.save(dbUsers);

        // Créer un nouvel objet UserDTO à partir de l'utilisateur enregistré
        UserDTO savedUserDTO = new UserDTO();
        savedUserDTO.setId(savedUsers.getId());
        savedUserDTO.setLogin(savedUsers.getLogin());
        savedUserDTO.setPwd(savedUsers.getPwd());
        savedUserDTO.setAccount(savedUsers.getAccount());
        savedUserDTO.setLastName(savedUsers.getLastName());
        savedUserDTO.setSurName(savedUsers.getSurName());
        savedUserDTO.setEmail(savedUsers.getEmail());
        savedUserDTO.setCardList(savedUsers.getCardList());

        return savedUserDTO;
    }

    @Override
    public void deleteUser(Integer id) {
        // Trouver l'utilisateur dans la base de données à partir de son ID
        Users dbUsers = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Supprimer l'utilisateur de la base de données
        userRepository.delete(dbUsers);
    }

    public void addCardToUser(Users user, Card card) {
        // Ajouter l'ID de la carte à la liste cardList de l'utilisateur
        card.setUser_id(user.getId());
        user.getCardList().add(card.getId());

        // Enregistrer l'utilisateur mis à jour dans la base de données
        userRepository.save(user);

        // Créer un objet RestTemplate
        RestTemplate restTemplate = new RestTemplate();

        // Construire les en-têtes de la requête
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Construire la requête HTTP POST avec le corps
        HttpEntity<Card> requestEntity = new HttpEntity<>(card, headers);

        // URL de l'API
        String apiUrl = "http://localhost:8081/api/cards/save";

        try {
            // Envoyer la requête et obtenir la réponse
            ResponseEntity<String> responseEntity = restTemplate.exchange(apiUrl, HttpMethod.POST, requestEntity, String.class);

            // Obtenir le code de statut et le corps de la réponse
            String responseBody = responseEntity.getBody();

            System.out.println("Pas d'erreur");
            System.out.println("Response body: " + responseBody);
        } catch (Exception e) {
            System.out.println("Erreur");
            e.printStackTrace();
        }
    }




    @Override
    public void removeCardFromUser(Integer cardId, Integer userId) {
        // Trouver l'utilisateur dans la base de données à partir de son ID
        Users dbUsers = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Créer un objet RestTemplate
        RestTemplate restTemplate = new RestTemplate();

        // Construire les en-têtes de la requête
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // URL de l'API pour trouver la carte par son ID
        String apiUrl = "http://localhost:8081/api/cards/findCard/" + cardId;

        try {
            // Envoyer la requête GET pour récupérer la carte par son ID
            ResponseEntity<Card> responseEntity = restTemplate.exchange(apiUrl, HttpMethod.GET, null, Card.class);

            // Vérifier si la carte a été trouvée
            if (responseEntity.getStatusCode() == HttpStatus.OK) {
                // Extraire la carte de la réponse
                Card dbCard = responseEntity.getBody();

                // Supprimer la carte de la liste de cartes de l'utilisateur
                // Supprimer la carte de la liste de cartes de l'utilisateur
                if (dbCard != null && dbUsers.getCardList() != null) {
                    dbUsers.getCardList().remove(dbCard);
                }

                // Enregistrer l'utilisateur mis à jour dans la base de données
                userRepository.save(dbUsers);

                System.out.println("La carte a été supprimée de la liste de l'utilisateur avec succès.");
            } else {
                System.out.println("La carte n'a pas été trouvée.");
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression de la carte de l'utilisateur : " + e.getMessage());
            e.printStackTrace();
        }
    }


    @Override
    public Users findByLogin(String login) {
        return userRepository.findByLogin(login).orElseThrow(() -> new RuntimeException("User not found"));
    }


    //@Override
    public Users findByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }
    @Override
    public void save(Users users) {
        userRepository.save(users);
    }

    /*
    @Override
    public List<Card> findCardsByUserId(int userId) {
        return cardRepository.findAllByUserId(userId);
    }
    */
    @Override
    public Users registerUser(Users user) {
        return userRepository.save(user); // Save the new user to the repository
    }
}