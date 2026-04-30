package com.ws101.deasiskenneth.service.com.ws101.deasiskenneth.service;

import com.ws101.deasiskenneth.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> productList = new ArrayList<>();
    private Long nextId = 1L;

    public ProductService() {
        productList.add(new Product(nextId++, "Laptop", "Gaming Laptop", 999.99, "Electronics", 10, "url1"));
        productList.add(new Product(nextId++, "Mouse", "Wireless Mouse", 25.50, "Accessories", 50, "url2"));
        productList.add(new Product(nextId++, "Keyboard", "Mechanical Keyboard", 89.99, "Accessories", 30, "url3"));
        productList.add(new Product(nextId++, "Monitor", "4K Monitor", 299.99, "Electronics", 15, "url4"));
        productList.add(new Product(nextId++, "Chair", "Gaming Chair", 150.00, "Furniture", 5, "url5"));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(productList);
    }

    public Optional<Product> getProductById(Long id) {
        return productList.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Product createProduct(Product product) {
        product.setId(nextId++);
        productList.add(product);
        return product;
    }

    public Optional<Product> updateProduct(Long id, Product updatedProduct) {
        return getProductById(id).map(existing -> {
            existing.setName(updatedProduct.getName());
            existing.setDescription(updatedProduct.getDescription());
            existing.setPrice(updatedProduct.getPrice());
            existing.setCategory(updatedProduct.getCategory());
            existing.setStockQuantity(updatedProduct.getStockQuantity());
            existing.setImageUrl(updatedProduct.getImageUrl());
            return existing;
        });
    }

    public boolean deleteProduct(Long id) {
        return productList.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> filterByCategory(String category) {
        return productList.stream().filter(p -> p.getCategory().equalsIgnoreCase(category)).toList();
    }

    public List<Product> filterByPrice(double min, double max) {
        return productList.stream().filter(p -> p.getPrice() >= min && p.getPrice() <= max).toList();
    }
}