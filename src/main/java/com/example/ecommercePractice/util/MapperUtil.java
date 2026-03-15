package com.example.ecommercePractice.util;
//Coonverts: Entity to DTO
//           DTO to Entity

import com.example.ecommercePractice.dto.ProductDTO;
import com.example.ecommercePractice.entity.Product;

public class MapperUtil {
    public static ProductDTO map(Product product){
        ProductDTO dto = new ProductDTO();
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        return dto;
    }
}
//2️⃣ What is MapperUtil?
//
//Your MapperUtil converts objects.
//
//Entity  → DTO
//DTO     → Entity
//
//
//It works like a translator.
//
//3️⃣ Explain Your Mapping Method
//public static ProductDTO map(Product product){
//
//
//Meaning:
//
//Static method (no object needed)
//
//Takes a Product entity
//
//Returns a ProductDTO
//
//Step 1
//ProductDTO dto = new ProductDTO();
//
//
//Creates an empty DTO object.
//
//dto = {
// name: null
// price: 0
//}
//
//Step 2
//dto.setName(product.getName());
//
//
//Copy name from entity → DTO.
//
//Example:
//
//product.getName() = "Laptop"
//
//
//Now DTO becomes:
//
//dto = {
// name: "Laptop"
// price: 0
//}
//
//Step 3
//dto.setPrice(product.getPrice());
//
//
//Copy price from entity → DTO.
//
//product.getPrice() = 800
//
//
//DTO becomes:
//
//dto = {
// name: "Laptop"
// price: 800
//}
//
//Step 4
//return dto;
//
//
//Return DTO to controller.
//
//Controller sends it as JSON to client.
//
//4️⃣ Complete Flow With DTO
//Database
//   ↓
//Product Entity
//   ↓
//MapperUtil.map()
//   ↓
//ProductDTO
//   ↓
//Controller
//   ↓
//JSON Response to Client
//
//
//Example response:
//
//{
// "name": "Laptop",
// "price": 800
//}
//
//5️⃣ Why Mapper is Important
//
//Without mapper:
//
//Controller directly uses Entity ❌
//
//
//With mapper:
//
//Controller → DTO → Client ✅
//
//
//Benefits:
//
//Security
//
//Clean API
//
//Hide internal fields
//
//Flexible API structure
//
//✅ Short Summary
//
//DTO
//→ Used to send safe data to client
//
//MapperUtil
//→ Converts Entity ↔ DTO
//
//Method:
//
//map(Product product)
//
//
//means:
//
//Take Product entity
//Copy fields
//Return ProductDTO