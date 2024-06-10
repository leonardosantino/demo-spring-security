package com.pimplerider.dto.response;

public record LoginResponse(String token, java.time.Instant expiresIn) {
}
