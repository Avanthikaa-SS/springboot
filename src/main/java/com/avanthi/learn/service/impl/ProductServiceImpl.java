package com.avanthi.learn.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.avanthi.learn.model.Product;
import com.avanthi.learn.repository.ProductRepository;
import com.avanthi.learn.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired 
    private ProductRepository productRepository; 
    @Override
    public Product createProduct(Product product) {
        return productRepository.save();
    }

    @Override
    public List<Product> getAllProducts() {
        
    }

    @Override
    public Product updateProductById(Long id, Product product) {
        
    }

    @Override
    public void deleteProductById(Long id) {
        
    }
    
}
