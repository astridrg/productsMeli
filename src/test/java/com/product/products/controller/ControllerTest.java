package com.product.products.controller;

import com.product.products.domain.model.Product;
import com.product.products.domain.serviceInterface.GetProduct;
import com.product.products.mocktests.MockProducts;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
public class ControllerTest {

    @Mock
    private GetProduct getProduct;

    private ProductController productController;

    @BeforeEach
    public void init(){
        productController = new ProductController(getProduct);
    }


    @Test
    public void getProductById(){
        Mockito.when(getProduct.getProduct(1)).thenReturn(MockProducts.product());
        ResponseEntity<Product> product = productController.getProductById(1);
        Assertions.assertEquals(MockProducts.product().getId(), product.getBody().getId());
    }

    @Test
    public void getAllProducts() {
        Mockito.when(getProduct.getAll()).thenReturn((MockProducts.products()));
        ResponseEntity<java.util.List<Product>> products = productController.getAllProducts();
        Assertions.assertEquals(MockProducts.products().size(), products.getBody().size());
    }
}
