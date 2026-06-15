package com.example.demo.Controller;

import com.example.demo.DTO.BuyCardRequest;
import com.example.demo.DTO.SellCardRequest;
import com.example.demo.Service.MarketServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/market")
public class MarketRestCrt {

    @Autowired
    private MarketServiceImpl marketService;

    @PostMapping("/sell")
    public ResponseEntity<Void> sellCard(@RequestBody SellCardRequest sellCardRequest) {
        marketService.sellCard(sellCardRequest.getUserId(), sellCardRequest.getCardId(), sellCardRequest.getPrice());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/buy")
    public ResponseEntity<Void> buyCard(@RequestBody BuyCardRequest buyCardRequest) {
        marketService.buyCard(buyCardRequest.getCardId(), buyCardRequest.getUserId());
        return ResponseEntity.ok().build();
    }
}