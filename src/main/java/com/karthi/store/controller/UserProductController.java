package com.karthi.store.controller;

import com.karthi.store.dto.UserProductRequest;
import com.karthi.store.model.UserProduct;
import com.karthi.store.service.UserProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/userproduct")
public class UserProductController {

    private final UserProductService userProductService;

    public UserProductController(UserProductService userProductService) {
        this.userProductService = userProductService;
    }

    @GetMapping
    public List<UserProduct> getUserProduct() {
        return userProductService.getUserProducts();
    }

    @PostMapping
    public String createUserProduct(
            @RequestBody UserProductRequest data) {

        userProductService.createUserProduct(data);

        return "Created UserProduct map";
    }
}