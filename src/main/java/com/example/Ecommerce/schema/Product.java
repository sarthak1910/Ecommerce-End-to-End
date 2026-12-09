package com.example.Ecommerce.schema;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data 
@AllArgsConstructor 
@NoArgsConstructor 
@Entity 
@Table (name = "products")
@Builder 
public class Product extends BaseEntity {

    @Column(nullable = false)
    private String title;
    @Column (columnDefinition = "TEXT")
    private String description;
    @Column (nullable = false)
    private  BigDecimal price;
    private String image;
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name ="category_id" ,nullable = false)
    private Category category;
    private String rating;
    
}
