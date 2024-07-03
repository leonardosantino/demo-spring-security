package com.pimplerider.service;

import com.pimplerider.exception.EmailAlreadyRegisteredException;
import com.pimplerider.model.entity.Customer;
import com.pimplerider.repository.CustomerRepository;
import com.pimplerider.security.PasswordEncoder;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    private final PasswordEncoder encoder;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
        this.encoder = new PasswordEncoder();
    }

    public Customer save(Customer customer) {
        emailAlreadyRegistered(customer.getEmail());
        customer.setPassword(encoder.encode(customer.getPassword()));

        return repository.save(customer);
    }

    public Customer findById(long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Customer not found"));
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public void emailAlreadyRegistered(String email){
        if (existsByEmail(email)) {
            throw new EmailAlreadyRegisteredException("Already registered");
        }
    }

    public boolean existsByEmail(String email){
        return repository.existsByEmail(email);
    }
}
