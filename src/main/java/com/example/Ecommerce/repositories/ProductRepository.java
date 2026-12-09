package com.example.Ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.schema.Product;
import java.util.List;

@Repository 
public interface ProductRepository extends  JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);

    @Query(nativeQuery = true,value = "SELECT DISTINCT category from Products")
    List<String> findAllCategory();     
    @Query("SELECT p FROM Product p Join Fetch p.category where p.id=:id")
    Product findProductDetailById(Long id);
}
