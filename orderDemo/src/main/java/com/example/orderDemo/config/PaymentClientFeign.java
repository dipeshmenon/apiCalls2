package com.example.orderDemo.config;

import com.example.orderDemo.dto.PaymentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "payment-service", url = "http://localhost:8081")
public interface PaymentClientFeign {

    @GetMapping("/payments/{orderId}")
    PaymentDTO getPayment(@PathVariable("orderId") Long orderId);
}

