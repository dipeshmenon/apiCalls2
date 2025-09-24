package com.example.orderDemo.service;

import com.example.orderDemo.config.PaymentClientFeign;
import com.example.orderDemo.config.PaymentClientRestTemplate;
import com.example.orderDemo.config.PaymentClientWebClient;
import com.example.orderDemo.dto.OrderRequest;
import com.example.orderDemo.dto.OrderResponse;
import com.example.orderDemo.entity.Orders;
import com.example.orderDemo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PaymentClientRestTemplate restTemplateClient;

    @Autowired
    private PaymentClientWebClient webClient;

    @Autowired
    private PaymentClientFeign feignClient;

    public OrderResponse createOrder(OrderRequest request) {
        Orders order = new Orders(null, request.getProductName(), request.getQuantity());
        order = orderRepository.save(order);
        return toResponse(order, null);
    }

    public OrderResponse getOrder(Long id, String method) {
        Orders order = orderRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Order not found"));

        String status = switch (method.toLowerCase()) {
            case "rest" -> restTemplateClient.getPaymentStatus(id);
            case "webclient" -> webClient.getPaymentStatus(id);
            case "feign" -> {
                try {
                    yield feignClient.getPayment(id).getStatus();
                } catch (Exception e) {
                    yield "NOT_FOUND";
                }
            }
            default -> "UNKNOWN_METHOD";
        };

        return toResponse(order, status);
    }

    private OrderResponse toResponse(Orders order, String paymentStatus) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setProductName(order.getProductName());
        response.setQuantity(order.getQuantity());
        response.setPaymentStatus(paymentStatus);
        return response;
    }
}
