package com.example.product_management;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> productList = new ArrayList<>();

    public ProductService() {
        productList.add(new Product(1, "Laptop Dell XPS", 25000000));
        productList.add(new Product(2, "iPhone 15 Pro Max", 30000000));
        productList.add(new Product(3, "Bàn phím cơ AKKO", 15000000));
    }

    public List<Product> getAllProducts() {
        return productList;
    }
}