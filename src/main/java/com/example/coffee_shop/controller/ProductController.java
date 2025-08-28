package com.example.coffee_shop.controller;

import com.example.coffee_shop.service.ProductService;
import com.example.coffee_shop.model.Product;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/products")
public class ProductController {
    private ProductService productService;

    public  ProductController(ProductService productService) {
        this.productService = productService;
    }

   @GetMapping
   public List<Product> getAllProducts(){
        return productService.getAllproduct();
   }
   @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id)
                .orElseThrow(() -> new RuntimeException("product not found"));

   }
   @PostMapping
    public Product addProduct(@RequestBody Product product){
        return productService.createProduct(product);

   }
   @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product){
        return productService.updateProduct(id, product);
   }

   @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
   }

}
