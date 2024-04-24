package com.pimplerider.repository;


import com.pimplerider.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {

    Customer findByName(String name);

    @Query("SELECT c FROM Customer c WHERE c.name = ?1 AND c.lastName = ?2")
    Customer findByNameAndLastName(String name, String lastName);
}
