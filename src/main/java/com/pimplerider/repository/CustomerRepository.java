package com.pimplerider.repository;

import com.pimplerider.model.entity.Customer;
import com.pimplerider.validation.EmailRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository
        extends JpaRepository<Customer, Long>, EmailRepository {
}
