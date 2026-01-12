package it.intume.ruteapi.exception.auth;

import it.intume.ruteapi.exception.RuteSuperException;
import org.springframework.http.HttpStatus;

public class RegisterException extends RuteSuperException {
	public RegisterException(HttpStatus status, String exception_code, String[] params) {
		super(status, exception_code, params);
	}

	public static RegisterException DUPLICATED() {
		return new RegisterException(HttpStatus.BAD_REQUEST, "DUPLICATED_REGISTER",
				RuteSuperException.EMPTY_PARAM);
	}

	public static RegisterException UNKNOWN() {
		return new RegisterException(HttpStatus.BAD_REQUEST, "UNKNOWN", RuteSuperException.EMPTY_PARAM);
	}
}
