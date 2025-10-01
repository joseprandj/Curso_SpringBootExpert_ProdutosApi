package com.github.joseprandj.SpringBootExpert_ProdutosApi.controller;

import com.github.joseprandj.SpringBootExpert_ProdutosApi.model.Product;
import com.github.joseprandj.SpringBootExpert_ProdutosApi.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("products")
public class ProductController {

    private ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable("id") Long id){
        return productRepository.findById(id).orElseThrow();
    };

    @GetMapping
    public List<Product> getAllProducts(@RequestParam("name") String name, @RequestParam("price") Double price){
        return productRepository.findByNameOrPrice(name, price);
    };

    @PostMapping
    public Product createProduct(@RequestBody Product product){
        productRepository.save(product);
        return product;
    };

    @PutMapping("{id}")
    public Product updateProduct(@PathVariable("id") Long id, @RequestBody Product product){
        product.setId(id);
        productRepository.save(product);
      return product;
    };

    @DeleteMapping("/{id}")
    public void deleteProductById(@PathVariable("id") Long id){
        productRepository.deleteById(id);
    };
}
