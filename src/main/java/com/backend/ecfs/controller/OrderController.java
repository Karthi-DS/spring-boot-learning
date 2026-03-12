package com.backend.ecfs.controller;

import com.backend.ecfs.entity.Order;
import com.backend.ecfs.service.OrderService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private OrderService service;

    public OrderController(OrderService service){
        this.service = service;
    }

    @GetMapping
    public List<Order> getAllOrders(){
        return service.getAll();
    }

    @PostMapping
    public void createOrder(@RequestBody Order data){
        service.createOrder(data);
    }

    @PutMapping
    public void updateOrder(@RequestBody Order data){
        service.updateOrder(data);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Integer id){
        service.deleteOrder(id);
    }
}