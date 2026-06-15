package com.example.demo.Controller;

import com.example.demo.DTO.CardDTO;
import com.example.demo.model.Card;

import com.example.demo.Service.CardServiceImpl;
import com.example.demo.model.LlmReq;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cards")
@CrossOrigin(origins = "http://localhost:8085")
public class CardRestCrt {

    @Autowired
    private CardServiceImpl cardService;

    @GetMapping
    public ResponseEntity<List<CardDTO>> getAllCards() {
        return ResponseEntity.ok(cardService.getAllCards());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CardDTO> getCardById(@PathVariable Integer id) {
        return ResponseEntity.ok(cardService.getCard(id));
    }

    @PostMapping
    public ResponseEntity<CardDTO> createCard(@RequestBody CardDTO cardDTO) {
        return ResponseEntity.ok(cardService.createCard(cardDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CardDTO> updateCard(@PathVariable Integer id, @RequestBody CardDTO cardDTO) {
        return ResponseEntity.ok(cardService.updateCard(id, cardDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCard(@PathVariable Integer id) {
        cardService.deleteCard(id);
        return ResponseEntity.ok().build();
    }
    @RequestMapping(method=RequestMethod.POST,value="/generateImage")
    public String generateImage(@RequestBody LlmReq prompt) {
        cardService.generateImage(prompt);
        return null;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveCard(@RequestBody Card card) {
        cardService.save(card);
        return ResponseEntity.ok("Card saved successfully.");
    }

    @GetMapping("/findCard/{id}")
    public ResponseEntity<Card> findCard(@PathVariable Integer id) {
        return ResponseEntity.ok(cardService.findCard(id));
    }

    /*
    @GetMapping("/count/user-id-zero")
    public long countCardsWithUserIdZero() {
        return cardService.countCardsWithUserIdZero();
    }

     */

}
