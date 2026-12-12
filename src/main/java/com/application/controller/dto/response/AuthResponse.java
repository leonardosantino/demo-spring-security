package com.application.controller.dto.response;

import java.time.Instant;

public record AuthResponse(Long id, String accessToken, Instant expiresAt) {}
