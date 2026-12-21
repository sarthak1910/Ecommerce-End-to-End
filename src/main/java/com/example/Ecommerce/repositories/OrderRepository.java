package com.example.Ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerce.schema.Order;

public interface OrderRepository extends JpaRepository<Order,Long> {
    
}
