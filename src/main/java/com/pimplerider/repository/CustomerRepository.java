package com.pimplerider.repository;

import com.pimplerider.model.entity.Customer;
import com.pimplerider.validation.EmailRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long>, EmailRepository {
}
