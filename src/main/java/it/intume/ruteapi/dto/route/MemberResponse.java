package it.intume.ruteapi.dto.route;

public record MemberResponse(
        Long user_no,
        String nickname,
        Short privilege
) {
}
