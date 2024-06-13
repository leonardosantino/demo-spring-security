package com.pimplerider.security;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    private final JwtEncoder jwtEncoder;

    private final String issuer = "pimplerider";
    private final long expiration = 36000;

    public String encode() {
        return encode(new HashMap<>());
    }

    public String encode(Map<String, Object> claims) {
        var instant =Instant.now();
        var parameters = JwtEncoderParameters.from(JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(instant)
                .notBefore(instant)
                .expiresAt(instant.plusSeconds(expiration))
                .claims(map -> map.putAll(claims))
                .build());

       return jwtEncoder.encode(parameters).getTokenValue();
    }

}
