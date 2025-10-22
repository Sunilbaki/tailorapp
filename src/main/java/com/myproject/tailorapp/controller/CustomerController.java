package com.myproject.tailorapp.controller;

import com.myproject.tailorapp.dto.CustomerDTO; // <-- Import DTOs
import com.myproject.tailorapp.dto.OrderDTO;
import com.myproject.tailorapp.dto.PaymentDTO;
import com.myproject.tailorapp.dto.CustomerOnboardingRequest;
import com.myproject.tailorapp.model.Customer;
import com.myproject.tailorapp.model.Order;
import com.myproject.tailorapp.repository.CustomerRepository;
import com.myproject.tailorapp.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors; // <-- Import Stream API

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerRepository customerRepository;

    // POST method still takes the Request DTO, but returns the CustomerDTO
    @PostMapping
    public ResponseEntity<CustomerDTO> addCustomer(@Valid @RequestBody CustomerOnboardingRequest request) {
        Customer newCustomer = customerService.createCustomerWithOrderAndPayment(request);
        // --- MAPPING LOGIC for the response ---
        CustomerDTO customerDTO = mapCustomerToDTO(newCustomer);
        // --- END MAPPING ---
        return new ResponseEntity<>(customerDTO, HttpStatus.CREATED);
    }

    // GET All method now returns List<CustomerDTO>
    @GetMapping
    public List<CustomerDTO> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        // --- MAPPING LOGIC ---
        return customers.stream()
                .map(this::mapCustomerToDTO) // Use the helper method
                .collect(Collectors.toList());
        // --- END MAPPING ---
    }

    // GET by ID method now returns CustomerDTO
    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable Long id) {
        return customerRepository.findById(id)
                .map(this::mapCustomerToDTO) // Map the found customer
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE method remains the same
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        if (!customerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        customerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // --- HELPER METHOD TO MAP CUSTOMER TO DTO ---
    private CustomerDTO mapCustomerToDTO(Customer customer) {
        List<OrderDTO> orderDTOs = Collections.emptyList(); // Default to empty list

        // Check if orders list is not null and not empty before mapping
        if (customer.getOrders() != null && !customer.getOrders().isEmpty()) {
            orderDTOs = customer.getOrders().stream().map(order -> {
                PaymentDTO paymentDTO = null;
                if (order.getPayment() != null) {
                     paymentDTO = new PaymentDTO(
                            order.getPayment().getId(),
                            order.getPayment().getTotalAmount(),
                            order.getPayment().getPaidAmount(),
                            order.getPayment().getRemainingAmount(),
                            order.getPayment().getPaymentStatus(),
                            order.getId(),
                            customer.getId() // Customer ID from the parent customer object
                    );
                }
                return new OrderDTO(
                        order.getId(),
                        order.getNumberOfDresses(),
                        order.getDressDetails(),
                        order.getDeadlineDate(),
                        order.getCreatedAt(),
                        customer.getId(), // Customer ID from the parent customer object
                        paymentDTO
                );
            }).collect(Collectors.toList());
        }

        return new CustomerDTO(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getPhone(),
                customer.getCreatedAt(),
                orderDTOs
        );
    }
    // --- END HELPER METHOD ---
}