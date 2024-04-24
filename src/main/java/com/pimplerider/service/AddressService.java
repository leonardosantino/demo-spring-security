package com.pimplerider.service;

import com.pimplerider.model.Address;
import com.pimplerider.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    @Autowired
    private AddressRepository repository;

    public Address save(Address address){
        return repository.save(address);
    }
}
