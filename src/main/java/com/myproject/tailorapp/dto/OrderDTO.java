package com.myproject.tailorapp.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class OrderDTO {
    private Long id;
    private int numberOfDresses;
    private String dressDetails;
    private LocalDate deadlineDate;
    private LocalDateTime createdAt;
    private Long customerId; // Include the ID of the customer
    private PaymentDTO payment; // Include the related PaymentDTO

    // Constructor, Getters, Setters...
    public OrderDTO(Long id, int numberOfDresses, String dressDetails, LocalDate deadlineDate, LocalDateTime createdAt, Long customerId, PaymentDTO payment) {
        this.id = id;
        this.numberOfDresses = numberOfDresses;
        this.dressDetails = dressDetails;
        this.deadlineDate = deadlineDate;
        this.createdAt = createdAt;
        this.customerId = customerId;
        this.payment = payment;
    }

    public Long getId() { return id; }
    public int getNumberOfDresses() { return numberOfDresses; }
    public String getDressDetails() { return dressDetails; }
    public LocalDate getDeadlineDate() { return deadlineDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Long getCustomerId() { return customerId; }
    public PaymentDTO getPayment() { return payment; }

    public void setId(Long id) { this.id = id; }
    public void setNumberOfDresses(int numberOfDresses) { this.numberOfDresses = numberOfDresses; }
    public void setDressDetails(String dressDetails) { this.dressDetails = dressDetails; }
    public void setDeadlineDate(LocalDate deadlineDate) { this.deadlineDate = deadlineDate; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public void setPayment(PaymentDTO payment) { this.payment = payment; }
}