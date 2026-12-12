package com.application.controller.dto.response;

import com.application.domain.object.Role;
import java.util.Set;

public record UserResponse(long id, String email, Set<Role> roles) {}
