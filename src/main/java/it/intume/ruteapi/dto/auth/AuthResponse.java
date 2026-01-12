package it.intume.ruteapi.dto.auth;

import it.intume.ruteapi.db.entity.UserProfile;
import it.intume.ruteapi.dto.user.ProfileResponse;
import jakarta.persistence.Column;

import java.time.OffsetDateTime;

public record AuthResponse(
	Long user_no,
	String nickname,
	OffsetDateTime lastLoginAt
) {
	public static AuthResponse from(UserProfile user) {
		return new AuthResponse(user.getId(), user.getNickname(), user.getLastLoginAt());
	}
}
