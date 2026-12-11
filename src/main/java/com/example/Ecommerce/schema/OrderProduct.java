package com.example.Ecommerce.schema;

import jakarta.persistence.Entity;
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
@Table(name = "order_product")
@Builder
@Entity
public class OrderProduct extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "order_id",nullable = false)
    private  Order order;
    @ManyToOne
    @JoinColumn(name = "product_id" , nullable = false)
    private  Product product;

    private Integer quantity;
}
