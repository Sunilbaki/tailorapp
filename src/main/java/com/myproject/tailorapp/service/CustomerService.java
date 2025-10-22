package com.myproject.tailorapp.service; // Make sure this package name is correct

import com.myproject.tailorapp.dto.CustomerOnboardingRequest;
import com.myproject.tailorapp.model.Customer;
import com.myproject.tailorapp.model.Order;
import com.myproject.tailorapp.model.Payment;
import com.myproject.tailorapp.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.math.BigDecimal; // <-- Make sure this is imported

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Transactional
    public Customer createCustomerWithOrderAndPayment(CustomerOnboardingRequest request) {
        // 1. Create the Customer
        Customer customer = new Customer();
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setPhone(request.getPhone());
        
        // 2. Create the Order
        Order order = new Order();
        order.setNumberOfDresses(request.getNumberOfDresses());
        order.setDressDetails(request.getDressDetails());
        order.setDeadlineDate(request.getDeadlineDate());
        
        // 3. Create the Payment
        Payment payment = new Payment();

        // --- SAFETY CHECK ---
        // Use BigDecimal.ZERO if the request sends null, to prevent crashes
        BigDecimal total = (request.getTotalAmount() != null) ? request.getTotalAmount() : BigDecimal.ZERO;
        BigDecimal paid = (request.getPaidAmount() != null) ? request.getPaidAmount() : BigDecimal.ZERO;

        payment.setTotalAmount(total);
        payment.setPaidAmount(paid);



        // Manually calculate and set the remaining amount for the response
        BigDecimal remaining = total.subtract(paid);
        payment.setRemainingAmount(remaining); // <-- ADD THIS LINE

        if (remaining.compareTo(BigDecimal.ZERO) <= 0) {
            payment.setPaymentStatus("PAID");
        } else {
            payment.setPaymentStatus("PENDING");
        }
    

        // 4. Link all objects together
        order.setCustomer(customer);        // Link Order to Customer
        payment.setOrder(order);            // Link Payment to Order
        order.setPayment(payment);          // Link Order back to Payment
        customer.setOrders(List.of(order)); // Link Customer back to Order

        // 5. Save the customer. Cascade will save the order and payment.
        return customerRepository.save(customer);
    }
}