package com.example.Ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Ecommerce.adapters.OrderAdapter;
import com.example.Ecommerce.dto.GetOrderResponseDto;
import com.example.Ecommerce.exceptions.ResourceNotFoundException;
import com.example.Ecommerce.repositories.OrderRepository;
import com.example.Ecommerce.repositories.OrderproductsRepository;
import com.example.Ecommerce.repositories.ProductRepository;
import com.example.Ecommerce.schema.Order;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private  final OrderRepository orderRepository;
    private  final OrderproductsRepository orderproductsRepository;
    private  final ProductRepository productRepository;
    private final OrderAdapter orderAdapter;
    
    public  List<GetOrderResponseDto> getAllOrders(){
        List<Order> order=orderRepository.findAll();
        return  orderAdapter.mapToGetOrderResponseDtoList(order);
    }
    public  GetOrderResponseDto getOrderById(Long id){
        Order order=orderRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Order Not Found"));
        return  orderAdapter.mapToGetOrderResponseDto(order);
    }
    public  void deleteOrderById(Long id){
        orderRepository.deleteById(id);
    }


}
