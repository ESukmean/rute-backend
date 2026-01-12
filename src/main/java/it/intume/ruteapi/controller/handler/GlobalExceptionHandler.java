package it.intume.ruteapi.controller.handler;

import it.intume.ruteapi.dto.GlobalErrorResponse;
import it.intume.ruteapi.dto.GlobalResponse;
import it.intume.ruteapi.exception.RuteSuperException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
	@ExceptionHandler(RuteSuperException.class)
	public ResponseEntity<@NonNull GlobalResponse<GlobalErrorResponse>> handleException(
			RuteSuperException e, HttpServletRequest httpReq) {

		return new ResponseEntity<>(GlobalResponse.fail(
				new GlobalErrorResponse(e.getMessage(), e.getLocalizedMessage(), e.getParams())),
				e.getStatus());
	}
}
