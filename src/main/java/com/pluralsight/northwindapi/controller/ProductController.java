package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    List<Product> products = new ArrayList<>();

    ProductController(){
        products.add(new Product(1, "Chai", new BigDecimal("18.00")));
        products.add(new Product(2, "Chang", new BigDecimal("19.00")));
        products.add(new Product(3, "Aniseed Syrup", new BigDecimal("10.00")));
        products.add(new Product(4, "Chef Anton's Cajun Seasoning", new BigDecimal("22.00")));
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return products;
    }
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id){
        for (Product p : products){
            if (p.getProductID() == id) {
                return p;
            }
        }
        return null;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product){
        product.setProductID(products.size() + 1);
        products.add(product);
        return product;
    }

}

