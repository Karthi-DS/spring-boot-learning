package com.backend.ecfs.controller;

import com.backend.ecfs.entity.Customer;
import com.backend.ecfs.service.CustomerService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private CustomerService service;

    public CustomerController(CustomerService service){
        this.service = service;
    }

    @GetMapping
    public List<Customer> getAllCustomers(){
        return service.getAll();
    }

    @PostMapping
    public void createCustomer(@RequestBody Customer data){
        service.createCustomer(data);
    }

    @PutMapping
    public void updateCustomer(@RequestBody Customer data){
        service.updateCustomer(data);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Integer id){
        service.deleteCustomer(id);
    }
}