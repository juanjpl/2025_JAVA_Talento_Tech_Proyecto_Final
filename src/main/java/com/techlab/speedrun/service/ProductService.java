package com.techlab.speedrun.service;

import com.techlab.speedrun.entity.Product;
import com.techlab.speedrun.repository.IProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {


    private final IProductRepository productRepository;

    public ProductService(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product) {

        System.out.println("Creating product " + product);

        return this.productRepository.save(product);
    }
}
