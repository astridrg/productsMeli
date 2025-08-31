package com.product.products.configProduct;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.product.products.domain.model.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.ResourceUtils;
import java.io.File;
import java.io.IOException;
import java.util.List;

@Configuration
public class ConfigurationProduct {

    @Bean
    public List<Product> products() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File file = ResourceUtils.getFile("classpath:products.json");
        return objectMapper.readValue(file, new TypeReference<List<Product>>() {
        });
    }
}

