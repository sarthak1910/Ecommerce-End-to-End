package com.example.Ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.dto.CreateOrderRequestDTO;
import com.example.Ecommerce.dto.GetOrderResponseDto;
import com.example.Ecommerce.service.OrderService;
import com.example.Ecommerce.utils.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private  final OrderService orderService;
    @GetMapping
    public ResponseEntity<ApiResponse<List<GetOrderResponseDto>>> getAllOrders(){
        List<GetOrderResponseDto> orderResponseDtos=orderService.getAllOrders();
        return  ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(orderResponseDtos, "Order Fetched Successfully"));

    };

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetOrderResponseDto>> getOrderById(@PathVariable Long id){
          GetOrderResponseDto orderResponseDto= orderService.getOrderById(id);
          return  ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(orderResponseDto, "Order Fetched Succesfully"));

    }
    @DeleteMapping("/{id}")
    public  ResponseEntity<ApiResponse<Void>> deleteOrderById(@PathVariable Long id){
          orderService.deleteOrderById(id);
          return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(null, "Order is Deleted Succellfully"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<GetOrderResponseDto>> createOrder(@RequestBody CreateOrderRequestDTO createOrderRequestDTO){
          GetOrderResponseDto orderResponseDto=orderService.createOrder(createOrderRequestDTO);
          return  ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(orderResponseDto, "Order Is Created Succesfully"));
    }
    

    
}
