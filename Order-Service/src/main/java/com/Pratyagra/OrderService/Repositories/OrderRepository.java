package com.Pratyagra.OrderService.Repositories;

import com.Pratyagra.OrderService.Entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
