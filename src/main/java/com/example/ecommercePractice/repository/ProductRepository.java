package com.example.ecommercePractice.repository;
//Handles database operations

import com.example.ecommercePractice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
//Automatically gives methods: save(), findAll(), findById(), deleteByID() .
//No SQL required.