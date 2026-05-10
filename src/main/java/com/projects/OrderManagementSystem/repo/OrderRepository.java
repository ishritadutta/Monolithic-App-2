package com.projects.OrderManagementSystem.repo;

import com.projects.OrderManagementSystem.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}