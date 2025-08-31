package com.product.products.mocktests;

import com.product.products.domain.model.Product;

import java.util.ArrayList;
import java.util.List;

public class MockProducts {

    public static Product product() {
        Product product = new Product();
        product.setId(1);
        product.setName("Laptop");
        product.setCost(new java.math.BigDecimal("999.99"));
        product.setCoin("USD");
        product.setCategory("Electronics");
        product.setCondition("New");
        product.setUrlImagen(java.util.Arrays.asList("https://example.com/laptop1.jpg", "https://example.com/laptop2.jpg"));
        product.setStock(50);
        product.setDescription("A high-performance laptop suitable for all your computing needs.");
        return product;
    }

    public static List<Product> products() {
        List<Product> products = new ArrayList<>();
        products.add(product());
        return  products;
    }
}
