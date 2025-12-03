package com.techlab.speedrun.repository;

import com.techlab.speedrun.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
//<Tipo de dato, tipo de dato del ID>  --->> Entidad a generar
public interface IProductRepository extends JpaRepository<Product, Long> {



}
