package com.pimplerider.controller;

import com.pimplerider.model.entity.Customer;
import com.pimplerider.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService service;

    @PostMapping
    public Customer save(@RequestBody Customer customer) {
        return service.save(customer);
    }

    @GetMapping("/{id}")
    public Customer findById(@PathVariable long id) {
        return service.findById(id);
    }

    @GetMapping
    public List<Customer> listAll() {
        return service.findAll();
    }
}
