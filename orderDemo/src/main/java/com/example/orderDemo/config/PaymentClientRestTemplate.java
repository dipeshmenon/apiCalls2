package com.example.orderDemo.config;

import com.example.orderDemo.dto.PaymentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class PaymentClientRestTemplate {

    @Autowired
    private RestTemplate restTemplate;

    public String getPaymentStatus(Long orderId) {
        try {
            ResponseEntity<PaymentDTO> response = restTemplate.getForEntity(
                    "http://localhost:8081/payments/" + orderId, PaymentDTO.class);
            return response.getBody().getStatus();
        } catch (HttpClientErrorException.NotFound e) {
            return "NOT_FOUND";
        }
    }
}

