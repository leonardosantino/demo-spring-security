package com.pimplerider.security;

import lombok.Data;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Data
@Component
public class TokenEncoder {
    private static final String ISSUER = "pimplerider";
    private static final long EXPIRATION = 3600;

    private final JwtEncoder jwtEncoder;

    public TokenEncoder(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public String encode() {
        return encode(new HashMap<>());
    }

    public String encode(Map<String, Object> claims) {
        var instant = Instant.now();
        var parameters = JwtEncoderParameters.from(JwtClaimsSet.builder()
                .issuer(ISSUER)
                .issuedAt(instant)
                .notBefore(instant)
                .expiresAt(instant.plusSeconds(EXPIRATION))
                .claims(map -> map.putAll(claims))
                .build());

        return jwtEncoder.encode(parameters).getTokenValue();
    }

}
