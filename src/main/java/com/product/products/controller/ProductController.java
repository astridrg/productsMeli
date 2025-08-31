package com.product.products.controller;

import com.product.products.domain.model.Product;
import com.product.products.domain.serviceInterface.GetProduct;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/product")
public class ProductController {

    private GetProduct getProduct;

    public ProductController(GetProduct getProduct) {
        this.getProduct = getProduct;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = getProduct.getProduct(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/all")
    public ResponseEntity <List<Product>> getAllProducts( ) {
         List<Product> products = getProduct.getAll();
        return ResponseEntity.ok(products);
    }
}
