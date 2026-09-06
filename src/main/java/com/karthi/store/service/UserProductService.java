package com.karthi.store.service;

import com.karthi.store.dto.UserProductRequest;
import com.karthi.store.model.Product;
import com.karthi.store.model.User;
import com.karthi.store.model.UserProduct;
import com.karthi.store.repository.ProductRepository;
import com.karthi.store.repository.UserProductRepository;
import com.karthi.store.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserProductService {

    private final UserProductRepository userProductRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public UserProductService(
            UserProductRepository userProductRepository,
            UserRepository userRepository,
            ProductRepository productRepository) {

        this.userProductRepository = userProductRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    public List<UserProduct> getUserProducts() {
        return userProductRepository.findAll();
    }

    public UserProduct createUserProduct(UserProductRequest data) {

        User user = userRepository.findById(data.getUser_id())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(data.getProduct_id())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        UserProduct userProduct = new UserProduct();

        userProduct.setUser(user);
        userProduct.setProduct(product);
        userProduct.setQuantity(data.getQuantity());

        return userProductRepository.save(userProduct);
    }
}
