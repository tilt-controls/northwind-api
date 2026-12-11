package com.pluralsight.northwindapi.model;

import java.math.BigDecimal;

public class Product {
    Integer productID;
    String productName;
    BigDecimal unitPrice;

    public Product() {
    }

    public Product(Integer productID, String productName, BigDecimal productPrice) {
        this.productID = productID;
        this.productName = productName;
        this.unitPrice = productPrice;
    }

    public Integer getProductID() {
        return productID;
    }

    public void setProductID(Integer productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}
