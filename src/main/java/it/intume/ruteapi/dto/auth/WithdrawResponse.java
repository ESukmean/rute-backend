package it.intume.ruteapi.dto.auth;

public record WithdrawResponse(
        Long user_no,
        Boolean withdrawn
) {
}
