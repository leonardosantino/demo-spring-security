package com.application.security.encoder;

import com.application.common.properties.JwtProperties;
import java.time.Instant;
import java.util.Map;
import lombok.Data;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

@Data
@Component
public class JwtUtil {
    private final JwtProperties jwtProperties;
    private final JwtEncoder jwtEncoder;

    public JwtUtil(JwtProperties jwtProperties, JwtEncoder jwtEncoder) {
        this.jwtProperties = jwtProperties;
        this.jwtEncoder = jwtEncoder;
    }

    public Jwt encode(Long id, Map<String, Object> claims) {
        var now = Instant.now();
        var expiresAt = now.plusSeconds(jwtProperties.expiresAt());

        var parameters =
                JwtEncoderParameters.from(
                        JwtClaimsSet.builder()
                                .id(id.toString())
                                .issuer(jwtProperties.issuer())
                                .issuedAt(now)
                                .notBefore(now)
                                .expiresAt(expiresAt)
                                .claims(map -> map.putAll(claims))
                                .build());

        var jwt = jwtEncoder.encode(parameters);

        return new Jwt(jwt.getId(), jwt.getTokenValue(), expiresAt);
    }
}
