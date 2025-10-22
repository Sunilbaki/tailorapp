package com.myproject.tailorapp.model; // Use your package name

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // This breaks the loop by not including "orders" inside the customer
    @JsonIgnoreProperties("orders") // <-- FIX #1
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
    
    @Column(nullable = false)
    private int numberOfDresses;
    
    private String dressDetails;
    
    @Column(nullable = false)
    private LocalDate deadlineDate;

    // This breaks the loop by not including "order" inside the payment
    @JsonIgnoreProperties("order") // <-- FIX #2
    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Payment payment;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); }

    // --- All Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public int getNumberOfDresses() { return numberOfDresses; }
    public void setNumberOfDresses(int numberOfDresses) { this.numberOfDresses = numberOfDresses; }
    public String getDressDetails() { return dressDetails; }
    public void setDressDetails(String dressDetails) { this.dressDetails = dressDetails; }
    public LocalDate getDeadlineDate() { return deadlineDate; }
    public void setDeadlineDate(LocalDate deadlineDate) { this.deadlineDate = deadlineDate; }
    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}