package com.techlab.speedrun.controller;

import com.techlab.speedrun.entity.Product;
import com.techlab.speedrun.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController  //con esto se avisa que vamos a generar los endpoint de entrada

public class ProductController {

    //Inyecccion de dependencia
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    //Final de Inyeccion

    //Endpoint para crear un producto nuevo
    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product) {
        return this.productService.createProduct(product);
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
    return this.productService.getProductByID(id);
    }

    @GetMapping("/products")
    public List<Product> getAllProducts(@RequestParam(required = false , defaultValue = "") String name, @RequestParam(required = false , defaultValue = "") String category) {
        return this.productService.findAllProducts(name, category);
    }

    @PutMapping("/product/{id}")
    public Product updateProductByID(@PathVariable Long id, @RequestBody Product dataToUpdate){
        return this.productService.updateProductByID(id, dataToUpdate);
    }

    @DeleteMapping("/products/{id}")
    public Product deleteByID(@PathVariable Long id){
        return this.productService.deleteProductByID(id);
    }
}
