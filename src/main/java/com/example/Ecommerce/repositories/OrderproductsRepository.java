package com.example.Ecommerce.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerce.schema.OrderProduct;

public interface OrderproductsRepository extends JpaRepository<OrderProduct,Long> {
    List<OrderProduct> findByOrderId(Long id);
}
