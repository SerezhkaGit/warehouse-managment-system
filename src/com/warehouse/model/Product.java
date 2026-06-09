package com.warehouse.model;

import java.util.List;

public class Product {
    private String productName;
    private String index;

    public Product(String productIndex) {
        this.index = productIndex;
    }

    public Product(String productName, String index) {
        this.productName = productName;
        this.index = index;
    }

    public String getProductName() {
        return productName;
    }

    public String getIndex() {
        return index;
    }
}
