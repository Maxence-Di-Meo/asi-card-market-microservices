//package com.example.demo;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.reactive.function.client.WebClient;
//
//@Configuration
//public class WebConfig {
//
//    @Bean
//    public void webClient_Market() {
//
//        WebClient webClient = WebClient.builder()
//                .baseUrl("http://localhost:8082")
//                .defaultCookie("cookie-name", "cookie-value")
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .build();
//    }
//    @Bean
//    public void webClient_Card() {
//
//        WebClient webClient = WebClient.builder()
//                .baseUrl("http://localhost:8081")
//                .defaultCookie("cookie-name", "cookie-value")
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .build();
//    }
//}
//
//
