package com.backend.ecfs.service;

import com.backend.ecfs.entity.Order;
import com.backend.ecfs.repo.OrderRepo;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderService {

    private OrderRepo repo;

    OrderService(OrderRepo repo){
        this.repo = repo;
    }

    public List<Order> getAll(){
        return this.repo.findAll();
    }

    public void createOrder(Order data){
        this.repo.save(data);
    }

    public void updateOrder(Order data){
        this.repo.save(data);
    }

    public void deleteOrder(Integer id){
        this.repo.deleteById(id);
    }
}