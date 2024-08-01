package com.pimplerider.repository;

import com.pimplerider.model.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

interface AddressRepository extends JpaRepository<Address, Long> {
}
