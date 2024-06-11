package com.pimplerider.service;

import com.pimplerider.model.entity.Customer;
import com.pimplerider.repository.CustomerRepository;
import com.pimplerider.security.PasswordEncoder;
import com.pimplerider.validation.EmailValidation;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    private final EmailValidation emailValidation;
    private final PasswordEncoder encoder;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
        this.emailValidation = new EmailValidation(repository);
        this.encoder = new PasswordEncoder();
    }

    public Customer save(Customer customer) {
        emailValidation.emailAlreadyExists(customer.getEmail());
        customer.setPassword(encoder.encode(customer.getPassword()));

        return repository.save(customer);
    }

    public Customer findById(long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Customer not found"));
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }
}
