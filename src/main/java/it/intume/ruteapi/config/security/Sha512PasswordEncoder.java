package it.intume.ruteapi.config.security;

import org.springframework.context.annotation.Primary;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Component
@Primary
public class Sha512PasswordEncoder implements PasswordEncoder {
	@Override
	public String encode(CharSequence rawPassword) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-512");
			assert rawPassword != null;
			byte[] hashedBytes = md.digest(rawPassword.toString().getBytes(StandardCharsets.UTF_8));
			// You might need to handle salting appropriately here,
			// which often involves storing the salt alongside the hash in the DB
			return Base64.getEncoder().encodeToString(hashedBytes);
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException("SHA-512 algorithm not found", e);
		}
	}

	@Override
	public boolean matches(CharSequence rawPassword, String encodedPassword) {
		// Implement logic to extract salt if used, then encode the raw password and compare
		String hashedRaw = encode(rawPassword);
		assert hashedRaw != null;
		return hashedRaw.equals(encodedPassword);
	}
}
