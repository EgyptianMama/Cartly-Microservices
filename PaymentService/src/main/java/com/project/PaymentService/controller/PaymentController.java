package com.project.PaymentService.controller;

import com.project.PaymentService.model.dto.PaymentRequest;
import com.project.PaymentService.model.dto.PaymentResponse;
import com.project.PaymentService.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/make")
    public ResponseEntity<PaymentResponse> make(@Valid @RequestBody PaymentRequest paymentRequest) {
        return new ResponseEntity<>(paymentService.makePayment(paymentRequest), HttpStatus.OK);
    }

    @GetMapping("/show/{id}")
    public ResponseEntity<PaymentResponse> show(@PathVariable("id") Long paymentId) {
        return new ResponseEntity<>(paymentService.show(paymentId), HttpStatus.OK);
    }
}
