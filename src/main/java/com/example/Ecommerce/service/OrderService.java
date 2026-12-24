package com.example.Ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.Ecommerce.adapters.OrderAdapter;
import com.example.Ecommerce.dto.CreateOrderRequestDTO;
import com.example.Ecommerce.dto.GetOrderResponseDto;
import com.example.Ecommerce.exceptions.ResourceNotFoundException;
import com.example.Ecommerce.repositories.OrderRepository;
import com.example.Ecommerce.repositories.OrderproductsRepository;
import com.example.Ecommerce.repositories.ProductRepository;
import com.example.Ecommerce.schema.Order;
import com.example.Ecommerce.schema.OrderProduct;
import com.example.Ecommerce.schema.OrderStatus;
import com.example.Ecommerce.schema.Product;

import jakarta.transaction.Transactional;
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
    @Transactional
    public GetOrderResponseDto createOrder(CreateOrderRequestDTO createOrderRequestDTO){
       Order order=Order.builder()
                    .status(OrderStatus.PENDING)
                    .build();
      orderRepository.save(order);
      if(createOrderRequestDTO.getOrderItems()!=null){
       List<Long> productId=createOrderRequestDTO.getOrderItems().stream().map(item->item.getProductId()).collect(Collectors.toList());
       List<Product> products=productRepository.findAllById(productId);
       Map<Long, Product> productMap = products.stream().collect(Collectors.toMap(Product::getId, Function.identity()));
       for(Long id:productId){
        if(!productMap.containsKey(id)){
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
       }
       List<OrderProduct> orderProducts=new ArrayList<>();
       for(var itemdto:createOrderRequestDTO.getOrderItems()){
          Product product=productMap.get(itemdto.getProductId());
          orderProducts.add(OrderProduct.builder()
                                         .order(order)
                                         .product(product)
                                         .quantity(itemdto.getQuantity()!=null?itemdto.getQuantity():1)
                                         .build());

       }
       orderproductsRepository.saveAll(orderProducts);
      }
      return  orderAdapter.mapToGetOrderResponseDto(order);
    }

}
