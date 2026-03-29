package com.example.product_service;

import lombok.Data;

@Data
public class ProductDTO {
    Long id;
    public String productName;
    public Long price;
    public Long stock;
}
