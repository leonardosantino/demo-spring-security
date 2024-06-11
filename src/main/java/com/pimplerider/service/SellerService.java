package com.pimplerider.service;

import com.pimplerider.dto.request.UserRequest;
import com.pimplerider.model.Scope;
import com.pimplerider.model.entity.Seller;
import com.pimplerider.repository.SellerRepository;
import com.pimplerider.repository.UserRepository;
import com.pimplerider.security.PasswordEncoder;
import com.pimplerider.validation.EmailValidation;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerService {

    private final SellerRepository repository;
    private final EmailValidation validation;
    private final PasswordEncoder password;
    private final UserRepository userRepository;

    public SellerService(SellerRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.validation =  new EmailValidation(repository);
        this.password = new PasswordEncoder();

    }

    public Seller authenticate(UserRequest user) {
        var message = "User or password invalid";

        var userRepo = userRepository.findById(1L).orElseThrow(()->new EntityNotFoundException("User not found"));

        System.out.println(userRepo);

        var seller = repository.findByEmail(
                user.email()
        ).orElseThrow(()-> new EntityNotFoundException(message));
        System.out.println(seller);
        if(!password.matches(user.password(), seller.getPassword())){
            throw new EntityNotFoundException(message);
        }

        return seller;
    }

    public Seller save(Seller seller) {
        validation.emailAlreadyExists(seller.getEmail());

        seller.setPassword(password.encode(seller.getPassword()));
        seller.setScope(Scope.SELLER);

        return repository.save(seller);
    }

    public Seller findById(long id) {
        return repository.findById(id).orElseThrow(()->new EntityNotFoundException("Seller not found"));
    }


    public List<Seller> findAll() {
        return repository.findAll();
    }
}
