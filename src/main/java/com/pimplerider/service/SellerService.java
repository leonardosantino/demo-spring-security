package com.pimplerider.service;

import com.pimplerider.dto.request.UserRequest;
import com.pimplerider.exception.EmailAlreadyRegisteredException;
import com.pimplerider.model.Scope;
import com.pimplerider.model.entity.Seller;
import com.pimplerider.repository.SellerRepository;
import com.pimplerider.security.PasswordEncoder;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerService {

    private final SellerRepository repository;
    private final PasswordEncoder password;

    public SellerService(SellerRepository repository) {
        this.repository = repository;
        this.password = new PasswordEncoder();

    }

    public Seller authenticate(UserRequest user) {
        var seller = findByEmail(user.email());

        password.matches(user.password(), seller.getPassword());

        return seller;
    }

    public Seller save(Seller seller) {
        emailAlreadyRegistered(seller.getEmail());

        seller.setPassword(password.encode(seller.getPassword()));
        seller.setScope(Scope.SELLER);

        return repository.save(seller);
    }

    public Seller findById(long id) {
        return repository.findById(id).orElseThrow(()->new EntityNotFoundException("Not found"));
    }

    public Seller findByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(()->new EntityNotFoundException("Not Registered"));
    }

    public List<Seller> findAll() {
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
