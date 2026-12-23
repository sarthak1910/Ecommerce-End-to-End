package com.example.Ecommerce.adapters;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.Ecommerce.dto.GetOrderResponseDto;
import com.example.Ecommerce.dto.OrderItemResponseDto;
import com.example.Ecommerce.repositories.OrderproductsRepository;
import com.example.Ecommerce.schema.Order;
import com.example.Ecommerce.schema.OrderProduct;

import lombok.RequiredArgsConstructor;
@Component
@RequiredArgsConstructor
public class OrderAdapter {
    private  final OrderproductsRepository orderproductsRepository;
    public List<GetOrderResponseDto> mapToGetOrderResponseDtoList(List<Order> order){
     return   order.stream()
             .map(o->mapToGetOrderResponseDto(o))
             .collect(Collectors.toList());
    }
    public  GetOrderResponseDto mapToGetOrderResponseDto(Order order){
        List<OrderProduct> orderProducts=orderproductsRepository.findByOrderId(order.getId());
        List<OrderItemResponseDto> items=mapToOrderItemResponseDto(orderProducts);
        return GetOrderResponseDto.builder()
                                  .id(order.getId()) 
                                  .status(order.getStatus())
                                  .createdAt(order.getCreatedAt())
                                  .updatedAt(order.getUpdatedAt())
                                  .items(items)
                                  .build();
    }

    public  List<OrderItemResponseDto> mapToOrderItemResponseDto(List<OrderProduct> orderProducts){
        return orderProducts.stream()
                     .map(op->OrderItemResponseDto.builder()
                              .productId(op.getId())
                              .quantity(op.getQuantity())
                              .productName(op.getProduct().getTitle())
                              .productPrice(op.getProduct().getPrice())
                              .productImage(op.getProduct().getImage())
                              .totalPrice(op.getProduct().getPrice().multiply(BigDecimal.valueOf(op.getQuantity())))
                              .build())
                              .collect(Collectors.toList());
    }

}
