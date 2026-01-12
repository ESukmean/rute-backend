package it.intume.ruteapi.dto.user;

public record UserResponse(
        Long user_no,
        String nickname,
        Boolean is_withdrawn
) {
}
