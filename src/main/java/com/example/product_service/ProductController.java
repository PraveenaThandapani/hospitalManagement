package com.example.product_service;

import com.example.product_service.Product;
import com.example.product_service.ProductDTO;
import com.example.product_service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<Product> addProduct(@RequestBody ProductDTO prod){
        return new ResponseEntity<>(productService.addProduct(prod), HttpStatus.CREATED);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id){
        return ResponseEntity.ok(productService.getProduct(id));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Product> getByName(@PathVariable String name){
        return ResponseEntity.ok(productService.getProductByName(name));
    }

    @PutMapping("/update")
    public ResponseEntity<Product> update(@RequestBody ProductDTO prod){
        return ResponseEntity.ok(productService.updateProduct(prod.getId(), prod.getPrice(), prod.getStock()));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}