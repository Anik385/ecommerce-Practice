package com.example.ecommercePractice.dto;
//Used to send safe data to client.

public class ProductDTO {
    private String name;
    private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
//Why DTO? Example entity:
           //User, Password, email
          // You should not send password to client. DTO solves that.

//DTO is used to: Hide internal database structure, Send clean data to API responses, Improve security.

//Your DTO class is almost correct, but there is one small problem ⚠️.
//
//In your Product entity, the price is:
//
//private double price;
//
//
//But in your ProductDTO, you wrote:
//
//private String price;
//
//
//So this line in your mapper will cause an error:
//
//dto.setPrice(product.getPrice());
//
//
//because:
//
//product.getPrice() → double
//dto.setPrice() → expects String
//
//✅ Correct DTO
//
//You should change it to:
//
//public class ProductDTO {
//
//    private String name;
//    private double price;
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public double getPrice() {
//        return price;
//    }
//
//    public void setPrice(double price) {
//        this.price = price;
//    }
//}
//
//
//Now it matches the Product entity.
//
//1️⃣ What is a DTO?
//
//DTO means Data Transfer Object.
//
//Purpose:
//
//Send safe and controlled data from server to client.
//
//Without DTO:
//
//Controller → Entity → Client
//
//
//With DTO:
//
//Controller → DTO → Client
//
//
//This prevents exposing internal database fields.
//
//Example:
//
//Entity (Database)
//Product
//{
// id: 1
// name: "Laptop"
// price: 800
// createdDate: 2026
// internalCode: "A22X"
//}
//
//
//You should not send everything to client.
//
//DTO (API Response)
//{
// "name": "Laptop",
// "price": 800
//}
//
//
//Only necessary data is exposed.