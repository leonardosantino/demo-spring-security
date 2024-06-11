package com.pimplerider.controller;

import com.pimplerider.dto.request.UserRequest;
import com.pimplerider.dto.response.TokenResponse;
import com.pimplerider.dto.response.UserResponse;
import com.pimplerider.model.Scope;
import com.pimplerider.model.entity.Seller;
import com.pimplerider.security.TokenEncoder;
import com.pimplerider.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sellers")
public class SellerController {
    @Autowired
    private SellerService service;
    @Autowired
    private TokenEncoder tokenEncoder;

    @PostMapping("/sign-in")
    public UserResponse signIn(@RequestBody UserRequest user) {
        var id = service.authenticate(user).getId();
        var token = tokenEncoder.encode(Map.of("scope", Scope.SELLER));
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

    @GetMapping
    public List<Seller> listAll() {
        return service.findAll();
    }
}
