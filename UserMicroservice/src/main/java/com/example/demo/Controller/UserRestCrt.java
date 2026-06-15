package com.example.demo.Controller;

import com.example.demo.DTO.UserDTO;
//import com.example.demo.Service.CardServiceImpl;
import com.example.demo.Service.UserService;
import com.example.demo.Service.UserServiceImpl;
import com.example.demo.model.Card;
import com.example.demo.model.Users;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:8085")
public class UserRestCrt {

    @Autowired
    private UserService userService;

    @Value("${jwt.secret:dev_jwt_secret_change_me}")
    private String jwtSecret = "dev_jwt_secret_change_me";

    @Autowired
    private UserServiceImpl userServiceImpl;

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.getUser(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/addCardToUser")
    public ResponseEntity<String> addCardToUser(@RequestBody AddCardRequest request) {
        userService.addCardToUser(request.getUserId(), request.getCardId());
        return ResponseEntity.ok("Card added to user successfully");
    }
    /*
    @DeleteMapping("/removeCardFromUser")
    public ResponseEntity<String> removeCardFromUser(@RequestBody RequestObject request) {
        Integer userId = request.getUserId();
        Integer cardId = request.getCardId();
        userService.removeCardFromUser(cardId, userId);
        return ResponseEntity.ok("Card removed from user successfully");
    }

     */

    // Classe statique interne pour contenir les données de la requête
    public static class AddCardRequest {
        private Integer userId;
        private Integer cardId;

        // Getters et Setters
        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }

        public Integer getCardId() {
            return cardId;
        }

        public void setCardId(Integer cardId) {
            this.cardId = cardId;
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Integer id, @RequestBody UserDTO UserDTO) {
        return ResponseEntity.ok(userService.updateUser(id, UserDTO));
    }

    @PostMapping("/register")
    public ResponseEntity<Users> registerUser(@RequestBody Users user) {
        Users registeredUser = userService.registerUser(user);
        return ResponseEntity.ok(registeredUser);
    }


    /*
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Integer id, @RequestBody UserDTO userDTO) {
        return ResponseEntity.ok(userService.updateUser(id, userDTO));
    }
    */
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> verifyUser(@RequestBody Users user) {
        Users foundUser = userService.findByLogin(user.getLogin());
        if (foundUser != null && user.getPwd().equals(foundUser.getPwd())) {
            // Génération du jeton JWT
            String token = Jwts.builder()
                    .setSubject(user.getLogin())
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + 864_000_000)) // 10 jours
                    .signWith(SignatureAlgorithm.HS256, jwtSecret)
                    .compact();

            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("username", foundUser.getLogin());
            response.put("wallet", String.valueOf(foundUser.getAccount()));
            response.put("id", String.valueOf(foundUser.getId()));
            response.put("cardList", String.valueOf(foundUser.getCardList()));
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body(null); // renvoie null dans le corps pour 401
        }
    }


}

