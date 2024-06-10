package com.pimplerider.controller;

import com.pimplerider.dto.request.LoginRequest;
import com.pimplerider.dto.response.LoginResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/auth")
public class Authentication {
    @Autowired
    private JwtEncoder encoder;

    @PostMapping
    public LoginResponse authenticate(@RequestBody LoginRequest login) {

        var expiresAt = Instant.now().plusSeconds(60);

        var claims = JwtClaimsSet.builder()
                .claim("scope", "SELLER")
                .subject("1")
                .issuer("https://pimplerider.com")
                .issuedAt(Instant.now())
                .expiresAt(expiresAt)
                .build();

        var jwt = encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();

        return new LoginResponse(jwt, expiresAt);
    }

    @GetMapping
    public String getCsrfToken(HttpServletRequest request) {
        CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());

        return csrfToken.getToken();
    }
}
