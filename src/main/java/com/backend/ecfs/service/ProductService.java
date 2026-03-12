package com.backend.ecfs.service;

import com.backend.ecfs.entity.Product;
import com.backend.ecfs.repo.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {

    private ProductRepo repo;

    ProductService(ProductRepo repo){
        this.repo = repo;
    }

    public List<Product> getAll(){
        return this.repo.findAll();
    }

    public void createProduct(Product data){
        this.repo.save(data);
    }

    public void updateProduct(Product data){
        this.repo.save(data);
    }

    public void deleteProduct(Integer id){
        this.repo.deleteById(id);
    }
}
