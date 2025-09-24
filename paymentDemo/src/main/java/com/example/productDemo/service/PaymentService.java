package com.example.productDemo.service;

import com.example.productDemo.entity.Payment;
import com.example.productDemo.dto.PaymentDTO;
import com.example.productDemo.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public PaymentDTO createPayment(PaymentDTO dto) {
        Payment payment = new Payment(null, dto.getOrderId(), dto.getStatus());
        return toDTO(paymentRepository.save(payment));
    }

    public PaymentDTO getPaymentByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId)
                .map(this::toDTO)
                .orElse(null);
    }

    private PaymentDTO toDTO(Payment payment) {
        PaymentDTO dto = new PaymentDTO();
        dto.setOrderId(payment.getOrderId());
        dto.setStatus(payment.getStatus());
        return dto;
    }
}

