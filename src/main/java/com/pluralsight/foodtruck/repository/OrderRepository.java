package com.pluralsight.foodtruck.repository;

import com.pluralsight.foodtruck.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

// Reads and writes the orders table. Spring writes the class for us.
public interface OrderRepository extends JpaRepository<Order, Integer> {
}
