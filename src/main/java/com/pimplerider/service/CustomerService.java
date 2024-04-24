package com.pimplerider.service;

import com.pimplerider.model.Customer;
import com.pimplerider.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    public Customer save(Customer customer){
        return repository.save(customer);
    }

    public Customer findById(Integer id){
        return repository.findById(id).orElse(null);
    }

    public Customer update(Integer id, Customer customer) throws Exception {
        Customer c = findById(id);
        if(c != null){
            return repository.save(customer);
        }
        throw new Exception("Customer not found");
    }

    public void delete(Integer id){
        repository.deleteById(id);
    }
}