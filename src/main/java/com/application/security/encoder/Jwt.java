package com.application.security.encoder;

import java.time.Instant;

public record Jwt(String id, String tokenValue, Instant expiresAt) {}
