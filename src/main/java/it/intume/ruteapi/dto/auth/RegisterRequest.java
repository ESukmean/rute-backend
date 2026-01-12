package it.intume.ruteapi.dto.auth;

import org.springframework.security.crypto.password.PasswordEncoder;

public record RegisterRequest(
        String email,
        String password,
        String nickname
) {
	public RegisterRequest encryptPassword(PasswordEncoder encoder) {
		return new RegisterRequest(email, encoder.encode(password), nickname);
	}
}
