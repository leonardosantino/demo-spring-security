package com.pimplerider.service;

import com.pimplerider.model.Customer;
import com.pimplerider.repository.CustomerRepository;
import com.pimplerider.validation.EmailValidation;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final EmailValidation emailValidation;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
        this.emailValidation = new EmailValidation(customerRepository);
    }

    public Customer save(Customer customer) {
        emailValidation
               .existsByEmail(customer.getEmail());;

        return customerRepository.save(customer);
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Customer not found"));
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }
}
