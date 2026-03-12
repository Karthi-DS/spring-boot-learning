package com.backend.ecfs.controller;


import com.backend.ecfs.entity.Product;
import com.backend.ecfs.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService service;

    ProductController(ProductService service){
        this.service = service;
    }

    @GetMapping
    public List<Product> getAll(){
        return this.service.getAll();
    }

    @PostMapping
    public void addProduct(Product data){
        this.service.createProduct(data);
    }

    @PutMapping
    public void updateProduct(Product data){
        this.service.updateProduct(data);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(Integer id){
        this.service.deleteProduct(id);
    }
}
