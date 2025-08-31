package com.product.products.domain.serviceInterface;

import com.product.products.domain.model.Product;
import java.util.List;


public interface GetProduct {

    public Product getProduct(int id);

    public List<Product> getAll();
}
