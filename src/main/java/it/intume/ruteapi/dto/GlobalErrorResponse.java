package it.intume.ruteapi.dto;

public record GlobalErrorResponse(
		String error_id,
		String error_msg,
		String[] parameter
) {
}