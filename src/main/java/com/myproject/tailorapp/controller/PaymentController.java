package com.myproject.tailorapp.controller;

import com.myproject.tailorapp.dto.PaymentDTO; // <-- Import DTO
import com.myproject.tailorapp.model.Payment;
import com.myproject.tailorapp.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors; // <-- Import Stream API

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    @GetMapping
    public List<PaymentDTO> getAllPayments() { // <-- Return DTO List
        List<Payment> payments = paymentRepository.findAll();

        // --- MAPPING LOGIC ---
        // Convert each Payment entity to a PaymentDTO
        return payments.stream().map(payment -> new PaymentDTO(
                payment.getId(),
                payment.getTotalAmount(),
                payment.getPaidAmount(),
                payment.getRemainingAmount(), // This works because of @Formula
                payment.getPaymentStatus(),
                payment.getOrder().getId(), // Get Order ID
                payment.getOrder().getCustomer().getId() // Get Customer ID
        )).collect(Collectors.toList());
        // --- END MAPPING ---
    }
}