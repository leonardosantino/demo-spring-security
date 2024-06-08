package com.pimplerider.service;

import com.pimplerider.model.entity.Customer;
import com.pimplerider.repository.CustomerRepository;
import com.pimplerider.validation.EmailValidation;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    private final EmailValidation emailValidation;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
        this.emailValidation = new EmailValidation(repository);
    }

    public Customer save(Customer customer) {
        System.out.println(emailValidation);
        emailValidation
               .existsByEmail(customer.getEmail());;

        return repository.save(customer);
    }

    public Customer findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Customer not found"));
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }
}
