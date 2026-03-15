package com.example.ecommercePractice.service;
//Define business logic contract

import com.example.ecommercePractice.entity.Product;

import java.util.List;
//ProductService is written as an interface because it defines what the service should do, not how it does it.
// This is a core idea of Abstraction in OOP and is commonly used in Spring Boot layered architecture.
public interface ProductService {
    List<Product> getAllProducts();
    Product saveProduct(Product product);
}
//This is abstraction(OOP).

//1️⃣ Interface = Contract (What to do)
//public interface ProductService {
//    List<Product> getAllProducts();
//    Product saveProduct(Product product);
//}
//
//
//This interface only declares methods.
//It tells the system:
//
//Any class that implements ProductService must provide these methods.
//
//So it defines a contract.