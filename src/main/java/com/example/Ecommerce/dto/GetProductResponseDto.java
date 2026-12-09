package com.example.Ecommerce.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetProductResponseDto {
    private String title;
    private String description;
    private  BigDecimal price;
    private String image;
    private String rating;
}
