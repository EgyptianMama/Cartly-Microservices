package com.project.APIGateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/orderServiceFallback")
    public ResponseEntity<String> orderFallback() { return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Order Service Is Not Available."); }

    @GetMapping("/stockServiceFallback")
    public ResponseEntity<String> stockFallback() { return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Stock Service Is Not Available."); }

    @GetMapping("/paymentServiceFallback")
    public ResponseEntity<String> paymentFallback() { return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Payment Service Is Not Available."); }

    @GetMapping("/frontendServiceFallback")
    public ResponseEntity<String> frontendFallback() { return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Frontend Service Is Not Available."); }

    @GetMapping("/userServiceFallback")
    public ResponseEntity<String> userFallback() { return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("User Service Is Not Available."); }

    @GetMapping("/cartServiceFallback")
    public ResponseEntity<String> cartFallback() { return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Cart Service Is Not Available."); }

    @GetMapping("/notificationServiceFallback")
    public ResponseEntity<String> notificationFallback() { return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Notification Service Is Not Available."); }
}
