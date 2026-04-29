package com.project.OrderService.controller;

import com.project.OrderService.model.dto.*;
import com.project.OrderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<OrderResponse> place(@Valid @RequestBody OrderRequest orderRequest) {
        return new ResponseEntity<>(orderService.placeOrder(orderRequest), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<CartResponse> add(@Valid @RequestBody OrderCartRequest orderCartRequest) {
        return new ResponseEntity<>(orderService.addCart(orderCartRequest), HttpStatus.OK);
    }

    @GetMapping("/show/{id}")
    public ResponseEntity<ResponseOrderDetails> show(@PathVariable("id") Long orderId) {
        return new ResponseEntity<>(orderService.showOrder(orderId), HttpStatus.OK);
    }

    @GetMapping("/showData")
    public ResponseEntity<List<OrderData>> showData() {
        return new ResponseEntity<>(orderService.showData(), HttpStatus.OK);
    }
}
