package com.techlab.speedrun.service;

import com.techlab.speedrun.entity.Product;
import com.techlab.speedrun.repository.IProductRepository;
import com.techlab.speedrun.utils.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.techlab.speedrun.utils.StringUtils.validation;

@Service
public class ProductService {


    private final IProductRepository productRepository;
    private final StringUtils stringUtils;

    public ProductService(IProductRepository productRepository, StringUtils stringUtils) {
        this.productRepository = productRepository;
        this.stringUtils = stringUtils;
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
            return this.productRepository.findByNameContainingIgnoreCaseAndCategoryIgnoreCase(name, category);
        }

        if(!name.isEmpty()) {
            return this.productRepository.findByNameContainingIgnoreCase(name);
        }

        if(!category.isEmpty()) {
            return this.productRepository.findByCategoryContainingIgnoreCase(category);
        }
        return this.productRepository.findAll();
    }

    public Product updateProductByID(Long id, Product dataToUpdate){
        Product product = this.getProductByID(id);

        if(stringUtils.isEmpty(dataToUpdate.getName())){
            System.out.printf("Updating name of the file..... %s por %s",product.getName(),dataToUpdate.getName());
            product.setName(dataToUpdate.getName());
        }
       return this.productRepository.save(product);
    }

    public Product deleteProductByID(Long id){
     Product product = this.getProductByID(id);

     this.productRepository.delete(product);
     return product;
    }
}
