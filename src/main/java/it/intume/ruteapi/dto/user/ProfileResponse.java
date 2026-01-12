package it.intume.ruteapi.dto.user;

public record ProfileResponse(
        String nickname,
        Boolean has_profile
) {
}
