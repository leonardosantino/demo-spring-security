package com.pimplerider.controller;

import com.pimplerider.model.Customer;
import com.pimplerider.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @PostMapping
    public Customer save(@RequestBody Customer customer){
        return service.save(customer);
    }

    @GetMapping("/{id}")
    public Customer findById(@PathVariable Integer id){
        return service.findById(id);
    }
}