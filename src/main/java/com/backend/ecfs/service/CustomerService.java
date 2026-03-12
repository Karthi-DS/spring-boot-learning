package com.backend.ecfs.service;

import com.backend.ecfs.entity.Customer;
import com.backend.ecfs.repo.CustomerRepo;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CustomerService {

    private CustomerRepo repo;

    CustomerService(CustomerRepo repo){
        this.repo = repo;
    }

    public List<Customer> getAll(){
        return this.repo.findAll();
    }

    public void createCustomer(Customer data){
        this.repo.save(data);
    }

    public void updateCustomer(Customer data){
        this.repo.save(data);
    }

    public void deleteCustomer(Integer id){
        this.repo.deleteById(id);
    }
}