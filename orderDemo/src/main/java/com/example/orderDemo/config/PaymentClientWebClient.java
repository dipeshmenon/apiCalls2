package com.example.orderDemo.config;

import com.example.orderDemo.dto.PaymentDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class PaymentClientWebClient {

    private final WebClient webClient = WebClient.create("http://localhost:8081");

    public String getPaymentStatus(Long orderId) {
        try {
            return webClient.get()
                    .uri("/payments/{orderId}", orderId)
                    .retrieve()
                    .bodyToMono(PaymentDTO.class)
                    .map(PaymentDTO::getStatus)
                    .onErrorReturn("NOT_FOUND")
                    .block();
        } catch (Exception e) {
            return "NOT_FOUND";
        }
    }
}

