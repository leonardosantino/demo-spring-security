package com.application.controller;

import com.application.controller.dto.request.UserRequest;
import com.application.controller.dto.response.UserResponse;
import com.application.domain.entity.Seller;
import com.application.security.TokenEncoder;
import com.application.service.SellerService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        var userAuth = service.authenticate(user);

        var token = tokenEncoder.encode(
                Map.of("scope", userAuth.getRole().name())
        );

        return new UserResponse(userAuth.getId(), token);
    }

    @PostMapping
    public Seller save(@RequestBody Seller seller) {
        return service.save(seller);
    }

    @GetMapping("/{id}")
//    @PreAuthorize("hasAuthority('SCOPE_SELLER')")
    public Seller findById(@PathVariable long id) {
        return service.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}
