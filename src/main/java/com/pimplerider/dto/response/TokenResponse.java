package com.pimplerider.dto.response;

import java.time.Instant;

public record TokenResponse(String token, Instant expiresIn) {
}
