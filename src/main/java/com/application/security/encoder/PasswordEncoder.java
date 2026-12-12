package com.application.security.encoder;

import com.application.exception.UnauthorizedException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncoder {
    private final BCryptPasswordEncoder bCrypt;

    public PasswordEncoder() {
        this.bCrypt = new BCryptPasswordEncoder();
    }

    public String encode(String password) {
        return bCrypt.encode(password);
    }

    public void matches(String password, String encodedPassword) {
        if (bCrypt.matches(password, encodedPassword)) return;

        throw new UnauthorizedException("Unauthorized");
    }
}
