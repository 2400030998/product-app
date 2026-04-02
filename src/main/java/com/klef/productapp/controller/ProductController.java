package com.klef.productapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.klef.productapp.model.Product;
import com.klef.productapp.repository.ProductRepository;

@RestController
@RequestMapping("/99springapp1")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }
}