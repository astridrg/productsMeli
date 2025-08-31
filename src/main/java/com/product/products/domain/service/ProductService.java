package com.product.products.domain.service;

import com.product.products.domain.exception.ProductNotFoundException;
import com.product.products.domain.model.Product;
import com.product.products.domain.serviceInterface.GetProduct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements GetProduct {

    private List<Product> products;

    public ProductService(List<Product> products) {
        this.products = products;
    }

    public Product getProduct(int id) {
        return products.stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Not found"));
    }

    public List<Product> getAll() {
        return products;
    }
}
