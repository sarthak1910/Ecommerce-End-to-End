package com.example.Ecommerce.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Ecommerce.dto.CreateProductRequestDto;
import com.example.Ecommerce.dto.GetProductDetailResponseDto;
import com.example.Ecommerce.dto.GetProductResponseDto;
import com.example.Ecommerce.repositories.CategoryRepository;
import com.example.Ecommerce.repositories.ProductRepository;
import com.example.Ecommerce.schema.Category;
import com.example.Ecommerce.schema.Product;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ProductService {
    private  final ProductRepository productRepository;
    private  final CategoryRepository categoryRepository;

    public List<GetProductResponseDto> getAllProducts(){
        List<Product> product= productRepository.findAll();
        List<GetProductResponseDto> responseDtos=new ArrayList<>();
        for(Product p:product){
            GetProductResponseDto responseDto=GetProductResponseDto.builder()
                                              .title(p.getTitle())
                                              .description(p.getDescription())
                                              .price(p.getPrice())
                                              .image(p.getImage())
                                              .rating(p.getRating())
                                              .build();
            responseDtos.add(responseDto);                                  
        }
        return  responseDtos;
    }
    public GetProductResponseDto getProductById(Long id){
        Product product= productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        GetProductResponseDto responseDto=GetProductResponseDto.builder()
                                          .title(product.getTitle())
                                          .description(product.getDescription())
                                          .price(product.getPrice())
                                          .image(product.getImage())
                                          .rating(product.getRating())
                                          .build();
        return responseDto;                                  
    }
    public GetProductDetailResponseDto getProductDetailById(Long id){
        Product product=productRepository.findProductDetailById(id);
        GetProductDetailResponseDto  responseDto   =GetProductDetailResponseDto.builder()
                                          .title(product.getTitle())
                                          .description(product.getDescription())
                                          .price(product.getPrice())
                                          .image(product.getImage())
                                          .rating(product.getRating())
                                          .category(product.getCategory().getName())
                                          .build();
           return  responseDto;                               

    }
    public Product createProduct(CreateProductRequestDto requestDto){
        Category category = categoryRepository.findById(requestDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        Product p=Product.builder()
                  .title(requestDto.getTitle())
                  .description(requestDto.getDescription())
                  .price(requestDto.getPrice())
                  .image(requestDto.getImage())
                   .category(category)
                   .rating(requestDto.getRating())
                   .build();
        return  productRepository.save(p);
    }
    public  void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
    public List<Product> findbyCategoryname(String category){
       return  productRepository.findByCategory(category);
    }
    public  List<String> finduniqueCategory(){
        return productRepository.findAllCategory();
    }
}
