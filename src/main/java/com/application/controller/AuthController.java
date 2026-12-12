package com.application.controller;

import com.application.controller.dto.request.UserRequest;
import com.application.controller.dto.response.AuthResponse;
import com.application.domain.entity.User;
import com.application.security.encoder.JwtUtil;
import com.application.service.UserService;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService service;
    private final JwtUtil jwtUtil;

    private static final String scope = "scope";

    public AuthController(UserService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/sign-up")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse signUp(@RequestBody UserRequest request) {
        var user = service.signUp(new User(request.email(), request.password()));

        var jwt = jwtUtil.encode(user.getId(), Map.of(scope, user.getRoles()));

        return new AuthResponse(Long.valueOf(jwt.id()), jwt.tokenValue(), jwt.expiresAt());
    }

    @PostMapping("/sign-in")
    @ResponseStatus(HttpStatus.OK)
    public AuthResponse signIn(@RequestBody UserRequest request) {
        var user = service.signIn(new User(request.email(), request.password()));

        var jwt = jwtUtil.encode(user.getId(), Map.of(scope, user.getRoles()));

        return new AuthResponse(Long.valueOf(jwt.id()), jwt.tokenValue(), jwt.expiresAt());
    }
}
