package it.intume.ruteapi.dto.route;

public record AddMemberRequest(
        Long user_no,
        Short privilege
) {
}
