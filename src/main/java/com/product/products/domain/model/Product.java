package com.product.products.domain.model;

import java.math.BigDecimal;
import java.util.List;

public class Product {

    private int id;
    private String name;
    private BigDecimal cost;
    private String coin;
    private String category;
    private String condition;
    private List<String> urlImagen;
    private int stock;
    private String description;

    public Product() {
    }

    public Product(int id, String name, BigDecimal cost, String coin, String category, String condition, List<String> urlImagen, int stock, String description) {
        this.id = id;
        this.name = name;
        this.cost = cost;
        this.coin = coin;
        this.category = category;
        this.condition = condition;
        this.urlImagen = urlImagen;
        this.stock = stock;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public String getCoin() {
        return coin;
    }

    public void setCoin(String coin) {
        this.coin = coin;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public List<String> getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(List<String> urlImagen) {
        this.urlImagen = urlImagen;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
