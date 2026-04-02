package com.klef.productapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.productapp.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}