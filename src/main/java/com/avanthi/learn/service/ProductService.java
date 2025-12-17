package com.avanthi.learn.service;

import java.util.List;

import com.avanthi.learn.model.Product;

public interface ProductService {
    // CRUD
    Product createProduct(Product product);
    List<Product> getAllProducts();
    Product updateProductById(Long id, Product product);
    void deleteProductById(Long id);
}
