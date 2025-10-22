package com.myproject.tailorapp.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CustomerDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private LocalDateTime createdAt;
    private List<OrderDTO> orders; // Include a list of OrderDTOs

    // Constructor, Getters, Setters...
    public CustomerDTO(Long id, String firstName, String lastName, String phone, LocalDateTime createdAt, List<OrderDTO> orders) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.createdAt = createdAt;
        this.orders = orders;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<OrderDTO> getOrders() { return orders; }

    public void setId(Long id) { this.id = id; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setOrders(List<OrderDTO> orders) { this.orders = orders; }
}