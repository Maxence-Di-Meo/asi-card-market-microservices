package com.example.demo.Controller;

import com.example.demo.DTO.CardDTO;
import com.example.demo.Service.CardServiceImpl;
import com.example.demo.model.Card;
import com.example.demo.model.LlmReq;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CardRestCrtTest {

    @Mock
    private CardServiceImpl cardService;

    @InjectMocks
    private CardRestCrt cardRestCrt;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllCards() {
        List<CardDTO> cardList = new ArrayList<>();
        cardList.add(new CardDTO());

        when(cardService.getAllCards()).thenReturn(cardList);

        ResponseEntity<List<CardDTO>> response = cardRestCrt.getAllCards();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    public void testGetCardById() {
        CardDTO cardDTO = new CardDTO();
        cardDTO.setId(1);

        when(cardService.getCard(1)).thenReturn(cardDTO);

        ResponseEntity<CardDTO> response = cardRestCrt.getCardById(1);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getId());
    }

    @Test
    public void testCreateCard() {
        CardDTO cardDTO = new CardDTO();
        cardDTO.setId(1);

        when(cardService.createCard(cardDTO)).thenReturn(cardDTO);

        ResponseEntity<CardDTO> response = cardRestCrt.createCard(cardDTO);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getId());
    }

    @Test
    public void testUpdateCard() {
        CardDTO cardDTO = new CardDTO();
        cardDTO.setId(1);

        when(cardService.updateCard(1, cardDTO)).thenReturn(cardDTO);

        ResponseEntity<CardDTO> response = cardRestCrt.updateCard(1, cardDTO);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getId());
    }

    @Test
    public void testDeleteCard() {
        doNothing().when(cardService).deleteCard(1);

        ResponseEntity<?> response = cardRestCrt.deleteCard(1);

        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    public void testGenerateImage() {
        LlmReq prompt = new LlmReq();
        doNothing().when(cardService).generateImage(prompt);

        String response = cardRestCrt.generateImage(prompt);

        assertNull(response);
    }

    @Test
    public void testSaveCard() {
        Card card = new Card();
        doNothing().when(cardService).save(card);

        ResponseEntity<String> response = cardRestCrt.saveCard(card);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Card saved successfully.", response.getBody());
    }

    @Test
    public void testFindCard() {
        Card card = new Card();
        card.setId(1);

        when(cardService.findCard(1)).thenReturn(card);

        ResponseEntity<Card> response = cardRestCrt.findCard(1);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getId());
    }
}
