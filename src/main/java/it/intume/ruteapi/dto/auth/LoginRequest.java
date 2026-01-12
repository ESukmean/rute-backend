package it.intume.ruteapi.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
