package com.techlab.speedrun.service;

import com.techlab.speedrun.entity.Product;
import com.techlab.speedrun.repository.IProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Product getProductByID(long id) {
        Optional<Product> productOptional = this.productRepository.findById(id);
        if (productOptional.isEmpty()) {
            throw new RuntimeException("El producto no fue encontrado.");
        }
        return productOptional.get();
    }

    public List<Product> findAllProducts(String name, String category) {

        if(!name.isEmpty() && !category.isEmpty()) {
            return this.productRepository.findByNameContainingAndCategory(name, category);
        }

        if(!name.isEmpty()) {
            return this.productRepository.findByNameContainingIgnoreCase(name);
        }

        if(!category.isEmpty()) {
            return this.productRepository.findByNameContainingIgnoreCase(category);
        }
        return this.productRepository.findAll();
    }
}
