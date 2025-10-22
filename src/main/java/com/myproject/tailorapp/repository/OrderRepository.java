package com.myproject.tailorapp.repository;

import com.myproject.tailorapp.model.Order;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // ADD THIS NEW METHOD
    // Spring Data JPA automatically creates the query from the method name
    List<Order> findByDeadlineDate(LocalDate deadlineDate);
}
