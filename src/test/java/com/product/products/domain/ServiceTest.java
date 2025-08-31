package com.product.products.domain;

import com.product.products.domain.exception.ProductNotFoundException;
import com.product.products.domain.model.Product;
import com.product.products.domain.service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class ServiceTest {

    private ProductService productService;

    @Mock
    private List<Product> products;

    public void init(){

        productService=new ProductService(products);
    }

    @Test
    void getProduct_found() {
        Product product = new Product();
        ProductService service = new ProductService(List.of(product));
        Product result = service.getProduct(1);
        Assertions.assertEquals(product.getId(), result.getId());
    }

    @Test
    void getProduct_notFound() {
        ProductService service = new ProductService(List.of());
        Assertions.assertThrows(ProductNotFoundException.class, () -> service.getProduct(0));
    }

    @Test
    void getAll_returnsList() {
        Product product = new Product();
        ProductService service = new ProductService(List.of(product));
        List<Product> result = service.getAll();
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(product.getId(), result.get(0).getId());
    }

}
