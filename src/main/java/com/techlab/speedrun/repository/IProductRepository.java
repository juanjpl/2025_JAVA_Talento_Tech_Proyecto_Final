package com.techlab.speedrun.repository;

import com.techlab.speedrun.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
//<Tipo de dato, tipo de dato del ID>  --->> Entidad a generar
public interface IProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContaining(String name);

    List<Product> findByCategory(String name);

    List<Product> findByNameContainingAndCategory(String name, String category);

    List<Product> findByNameContainingIgnoreCase(String name);
}
