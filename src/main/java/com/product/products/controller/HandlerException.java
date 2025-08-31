package com.product.products.controller;

import com.product.products.domain.exception.ProductNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandlerException {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity handlerProductNotFoundException(ProductNotFoundException e) {
        return ResponseEntity.notFound().build();

    }
}
