package com.pimplerider.service;

import com.pimplerider.dto.request.UserRequest;
import com.pimplerider.exception.EmailAlreadyRegisteredException;
import com.pimplerider.model.Role;
import com.pimplerider.model.entity.Seller;
import com.pimplerider.repository.SellerRepository;
import com.pimplerider.security.PasswordEncoder;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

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
//        emailAlreadyRegistered(seller.getEmail());

        seller.setPassword(password.encode(seller.getPassword()));
        seller.setRole(Role.SELLER);

        return repository.save(seller);
    }

    public Seller findById(long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not found"));
    }

    public void delete(long id) {
        repository.deleteById(id);
    }

    private Seller findByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(() -> new EntityNotFoundException("Not Registered"));
    }

    private void emailAlreadyRegistered(String email) {
        if (existsByEmail(email)) {
            throw new EmailAlreadyRegisteredException("Already registered");
        }
    }

    private boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}
