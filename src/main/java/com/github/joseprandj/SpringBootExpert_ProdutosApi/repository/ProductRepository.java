package com.github.joseprandj.SpringBootExpert_ProdutosApi.repository;

import com.github.joseprandj.SpringBootExpert_ProdutosApi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameOrPrice(String name, Double price);
}
