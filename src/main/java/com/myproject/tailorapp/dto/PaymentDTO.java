package com.myproject.tailorapp.dto;

import java.math.BigDecimal;

// Simple class to hold ONLY the data we want to send for a Payment
public class PaymentDTO {
    private Long id;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private BigDecimal remainingAmount;
    private String paymentStatus;
    private Long orderId; // Include the ID of the related order
    private Long customerId; // Include the ID of the customer

    // --- Constructor (optional, but helpful) ---
    public PaymentDTO(Long id, BigDecimal totalAmount, BigDecimal paidAmount, BigDecimal remainingAmount, String paymentStatus, Long orderId, Long customerId) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.paidAmount = paidAmount;
        this.remainingAmount = remainingAmount;
        this.paymentStatus = paymentStatus;
        this.orderId = orderId;
        this.customerId = customerId;
    }

    // --- Getters (required by Jackson) ---
    public Long getId() { return id; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public BigDecimal getPaidAmount() { return paidAmount; }
    public BigDecimal getRemainingAmount() { return remainingAmount; }
    public String getPaymentStatus() { return paymentStatus; }
    public Long getOrderId() { return orderId; }
    public Long getCustomerId() { return customerId; }

    // --- Setters (optional, not strictly needed for returning data) ---
    public void setId(Long id) { this.id = id; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public void setPaidAmount(BigDecimal paidAmount) { this.paidAmount = paidAmount; }
    public void setRemainingAmount(BigDecimal remainingAmount) { this.remainingAmount = remainingAmount; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
}