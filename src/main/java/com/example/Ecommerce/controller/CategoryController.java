package com.example.Ecommerce.controller;



import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.dto.CreateCategoryRequestDto;
import com.example.Ecommerce.schema.Category;
import com.example.Ecommerce.service.CategoryService;

import lombok.RequiredArgsConstructor;


@RestController 
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

     @PostMapping
     public  Category createCategory(@RequestBody CreateCategoryRequestDto categoryRequestDto){
        return  categoryService.createCategory(categoryRequestDto);
     }
     @GetMapping
     public List<Category> getAllCategory(){
        return  categoryService.getAllCategory();
     }
     @GetMapping("/{id}")
     public Category getCategoryById(@PathVariable Long id){
        return categoryService.getCategoryById(id);
     }
     @DeleteMapping("/{id}")
     public  void delete(@PathVariable Long id){
         categoryService.deleteCategory(id);
     }
}
