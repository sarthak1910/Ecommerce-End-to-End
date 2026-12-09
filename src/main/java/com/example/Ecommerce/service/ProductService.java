package com.example.Ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Ecommerce.dto.CreateProductRequestDto;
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

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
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
