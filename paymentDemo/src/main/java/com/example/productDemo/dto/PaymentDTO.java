package com.example.productDemo.dto;

import lombok.Data;

@Data
public class PaymentDTO {
    private Long orderId;
    private String status;
}
