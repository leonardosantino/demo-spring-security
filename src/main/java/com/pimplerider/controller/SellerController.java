package com.pimplerider.controller;

import com.pimplerider.dto.request.UserRequest;
import com.pimplerider.dto.response.UserResponse;
import com.pimplerider.model.Role;
import com.pimplerider.model.entity.Seller;
import com.pimplerider.security.TokenEncoder;
import com.pimplerider.service.SellerService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/sellers")
public class SellerController {
    private final SellerService service;
    private final TokenEncoder tokenEncoder;

    public SellerController(SellerService service, TokenEncoder tokenEncoder) {
        this.service = service;
        this.tokenEncoder = tokenEncoder;
    }

    @PostMapping("/sign-in")
    public UserResponse signIn(@RequestBody UserRequest user) {
        var id = service.authenticate(user).getId();
        var token = tokenEncoder.encode(Map.of("scope", Role.SELLER));
        var expiresIn = Instant.now().plusSeconds(60);

        return new UserResponse(id, token, expiresIn);
    }

    @PostMapping
    public Seller save(@RequestBody Seller seller) {
        return service.save(seller);
    }

    @GetMapping("/{id}")
    public Seller findById(@PathVariable long id) {
        return service.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}
