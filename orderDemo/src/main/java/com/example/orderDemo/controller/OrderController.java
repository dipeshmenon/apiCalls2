package com.example.orderDemo.controller;

import com.example.orderDemo.dto.OrderRequest;
import com.example.orderDemo.dto.OrderResponse;
import com.example.orderDemo.entity.Orders;
import com.example.orderDemo.entity.Product;
import com.example.orderDemo.repository.OrderRepository;
import com.example.orderDemo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) {
        OrderResponse response = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrder(
            @PathVariable Long id,
            @RequestParam(defaultValue = "rest") String method) {
        try {
            OrderResponse response = orderService.getOrder(id, method);
            return ResponseEntity.ok(response);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
}
