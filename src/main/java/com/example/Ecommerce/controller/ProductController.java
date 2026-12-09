package com.example.Ecommerce.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.dto.CreateProductRequestDto;
import com.example.Ecommerce.dto.GetProductDetailResponseDto;
import com.example.Ecommerce.dto.GetProductResponseDto;
import com.example.Ecommerce.schema.Product;
import com.example.Ecommerce.service.ProductService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping ("/api/products")
@RequiredArgsConstructor 
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<GetProductResponseDto> getAllProducts(){
        return productService.getAllProducts();
    }
    @GetMapping("/{id}")
    public GetProductResponseDto getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }
    @GetMapping("/{id}/details")
    public GetProductDetailResponseDto getProductDetailById(@PathVariable Long id){
        return  productService.getProductDetailById(id);
    }
    @PostMapping 
    public Product createProduct(@RequestBody CreateProductRequestDto requestDto){
        return productService.createProduct(requestDto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        productService.deleteProduct(id);
    }

    @GetMapping ("/search")
    public List<Product> findByCategory(@RequestParam ("categoryName") String category){
        return productService.findbyCategoryname(category);
    }
    @GetMapping("/category")
    public List<String> findCategory(){
        return  productService.finduniqueCategory();
    }
    
    
}
