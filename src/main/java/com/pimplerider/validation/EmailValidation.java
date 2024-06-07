package com.pimplerider.validation;

import com.pimplerider.exception.EmailAlreadyExistsException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@AllArgsConstructor
public class EmailValidation {

    private EmailRepository repository;

    public void existsByEmail(String email){
        if (repository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email already exists");
        }
    }
}