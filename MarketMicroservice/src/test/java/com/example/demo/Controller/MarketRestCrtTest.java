package com.example.demo.Controller;

import com.example.demo.DTO.BuyCardRequest;
import com.example.demo.DTO.SellCardRequest;
import com.example.demo.Service.MarketServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

public class MarketRestCrtTest {

    @Mock
    private MarketServiceImpl marketService;

    @InjectMocks
    private MarketRestCrt marketRestCrt;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSellCard() {
        SellCardRequest sellCardRequest = new SellCardRequest();
        sellCardRequest.setUserId(1);
        sellCardRequest.setCardId(2);
        sellCardRequest.setPrice(100);

        doNothing().when(marketService).sellCard(1, 2, 100);

        ResponseEntity<Void> response = marketRestCrt.sellCard(sellCardRequest);

        assertEquals(200, response.getStatusCodeValue());
        verify(marketService).sellCard(1, 2, 100);
    }

    @Test
    public void testBuyCard() {
        BuyCardRequest buyCardRequest = new BuyCardRequest();
        buyCardRequest.setUserId(1);
        buyCardRequest.setCardId(2);

        doNothing().when(marketService).buyCard(2, 1);

        ResponseEntity<Void> response = marketRestCrt.buyCard(buyCardRequest);

        assertEquals(200, response.getStatusCodeValue());
        verify(marketService).buyCard(2, 1);
    }
}
