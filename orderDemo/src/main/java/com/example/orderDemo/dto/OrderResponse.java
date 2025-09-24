package com.example.orderDemo.dto;

import lombok.Data;

@Data
public class OrderResponse {
    private Long id;
    private String productName;
    private int quantity;
    private String paymentStatus;
}

