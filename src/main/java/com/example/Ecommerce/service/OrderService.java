package com.example.Ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Ecommerce.dto.GetOrderResponseDto;
import com.example.Ecommerce.repositories.OrderRepository;
import com.example.Ecommerce.repositories.OrderproductsRepository;
import com.example.Ecommerce.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private  final OrderRepository orderRepository;
    private  final OrderproductsRepository orderproductsRepository;
    private  final ProductRepository productRepository;
    
    public  List<GetOrderResponseDto> getAllOrders(){

        
    }

}
