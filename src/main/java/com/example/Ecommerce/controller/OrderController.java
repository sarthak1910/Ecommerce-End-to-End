package com.example.Ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.dto.GetOrderResponseDto;
import com.example.Ecommerce.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private  final OrderService orderService;
    @GetMapping
    public List<GetOrderResponseDto> getAllOrders(){

    };

    

    
}
