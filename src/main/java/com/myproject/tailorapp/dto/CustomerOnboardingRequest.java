package com.myproject.tailorapp.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CustomerOnboardingRequest {

    // Customer fields
    @NotEmpty
    private String firstName;
    private String lastName;
    private String phone;

    // Order fields
    @NotNull
    private Integer numberOfDresses;
    private String dressDetails;
    @NotNull
    private LocalDate deadlineDate;
    
    // Payment fields
    @NotNull
    private BigDecimal totalAmount;
    @NotNull
    private BigDecimal paidAmount;
    
    // --- Getters and Setters for all fields ---
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Integer getNumberOfDresses() { return numberOfDresses; }
    public void setNumberOfDresses(Integer numberOfDresses) { this.numberOfDresses = numberOfDresses; }
    public String getDressDetails() { return dressDetails; }
    public void setDressDetails(String dressDetails) { this.dressDetails = dressDetails; }
    public LocalDate getDeadlineDate() { return deadlineDate; }
    public void setDeadlineDate(LocalDate deadlineDate) { this.deadlineDate = deadlineDate; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public BigDecimal getPaidAmount() { return paidAmount; }
    public void setPaidAmount(BigDecimal paidAmount) { this.paidAmount = paidAmount; }
}