package com.pimplerider.validation;

import com.pimplerider.exception.EmailAlreadyExistsException;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class EmailValidation {

    private EmailRepository repository;

    public void emailAlreadyExists(String email){
        if (repository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("E-mail already registered");
        }
    }

    public boolean existsByEmail(String email){
        return repository.existsByEmail(email);
    }
}