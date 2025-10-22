package com.myproject.tailorapp.controller;

import com.myproject.tailorapp.dto.OrderDTO; // <-- Import DTOs
import com.myproject.tailorapp.dto.PaymentDTO;
import com.myproject.tailorapp.model.Order;
import com.myproject.tailorapp.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors; // <-- Import Stream API

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/due-today")
    public List<OrderDTO> getOrdersDueToday() { // <-- Return DTO List
        LocalDate today = LocalDate.now();
        List<Order> orders = orderRepository.findByDeadlineDate(today);

        // --- MAPPING LOGIC ---
        return orders.stream().map(order -> {
            // Map the Payment first
            PaymentDTO paymentDTO = null;
            if (order.getPayment() != null) {
                paymentDTO = new PaymentDTO(
                        order.getPayment().getId(),
                        order.getPayment().getTotalAmount(),
                        order.getPayment().getPaidAmount(),
                        order.getPayment().getRemainingAmount(), // Use @Formula result
                        order.getPayment().getPaymentStatus(),
                        order.getId(), // Order ID
                        order.getCustomer().getId() // Customer ID
                );
            }
            // Now map the Order, including the PaymentDTO
            return new OrderDTO(
                    order.getId(),
                    order.getNumberOfDresses(),
                    order.getDressDetails(),
                    order.getDeadlineDate(),
                    order.getCreatedAt(),
                    order.getCustomer().getId(), // Get Customer ID
                    paymentDTO // Include the mapped PaymentDTO
            );
        }).collect(Collectors.toList());
        // --- END MAPPING ---
    }
}