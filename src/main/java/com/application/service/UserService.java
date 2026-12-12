package com.application.service;

import com.application.domain.entity.User;
import com.application.domain.object.Role;
import com.application.exception.ConflictException;
import com.application.exception.NotFoundException;
import com.application.repository.UserRepository;
import com.application.security.encoder.PasswordEncoder;
import java.time.Instant;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new PasswordEncoder();
    }

    public User signUp(User user) {
        emailAlreadyRegistered(user.getEmail());

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Set.of(Role.USER));

        user.setCreatedAt(Instant.now());

        return userRepository.save(user);
    }

    public User signIn(User request) {
        var user = findByEmail(request.getEmail());

        passwordEncoder.matches(request.getPassword(), user.getPassword());

        return user;
    }

    public User findById(long id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException("Not Found"));
    }

    private User findByEmail(String email) {
        return userRepository
                .findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Not Found"));
    }

    private void emailAlreadyRegistered(String email) {
        if (existsByEmail(email)) {
            throw new ConflictException("Email Already Registered");
        }
    }

    private boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
