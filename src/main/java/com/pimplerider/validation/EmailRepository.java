package com.pimplerider.validation;

public interface EmailRepository {
    boolean existsByEmail(String email);
}
