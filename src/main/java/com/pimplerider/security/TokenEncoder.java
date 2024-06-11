package com.pimplerider.security;

import lombok.Data;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;

@Data
@Component
public class TokenEncoder {

    private final String issuer = "pimplerider";
    private final JwtEncoder jwtEncoder;

    public TokenEncoder(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public String encode(Map<String, Object> claims) {
        var instant = Instant.now();

        var parameters = JwtEncoderParameters.from( JwtClaimsSet.builder()
                .claims(map -> map.putAll(claims))
                .issuer(issuer)
                .issuedAt(instant)
                .expiresAt(instant.plusSeconds(60))
                .build());

       return jwtEncoder.encode(parameters).getTokenValue();
    }

}
