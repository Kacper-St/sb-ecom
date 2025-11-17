package com.ecommerce.project.service;

import com.ecommerce.project.model.Product;
import org.springframework.data.repository.Repository;

import java.util.List;

interface ProductRepository extends Repository<Product, Long> {
    List<Product> findAll();
}
