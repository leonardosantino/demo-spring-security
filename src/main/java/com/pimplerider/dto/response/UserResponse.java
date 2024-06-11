package com.pimplerider.dto.response;

import java.time.Instant;

public record UserResponse(long id, String token, Instant expiresIn) {
}
