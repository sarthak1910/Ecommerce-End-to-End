package com.example.Ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerce.schema.OrderProduct;

public interface OrderproductsRepository extends JpaRepository<OrderProduct,Long> {
    
}
