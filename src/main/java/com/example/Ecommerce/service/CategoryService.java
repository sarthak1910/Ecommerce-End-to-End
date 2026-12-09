package com.example.Ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Ecommerce.dto.CreateCategoryRequestDto;
import com.example.Ecommerce.repositories.CategoryRepository;
import com.example.Ecommerce.schema.Category;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CategoryService {
    private  final CategoryRepository categoryRepository;
    public  Category createCategory(CreateCategoryRequestDto createCategoryRequestDto){
         Category c=Category.builder()
                    .name(createCategoryRequestDto.getName())
                    .build();
        return categoryRepository.save(c);
    }
    public  List<Category> getAllCategory(){
        return  categoryRepository.findAll();
    }
    public  Category getCategoryById(Long id){
        return  categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
    }
    public  void deleteCategory(Long id){
        categoryRepository.deleteById(id);
    }
}
