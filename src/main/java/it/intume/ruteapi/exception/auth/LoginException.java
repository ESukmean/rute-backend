package it.intume.ruteapi.exception.auth;

import it.intume.ruteapi.exception.RuteSuperException;
import org.springframework.http.HttpStatus;

public class LoginException extends RuteSuperException {
	public LoginException(HttpStatus status, String exception_code, String[] params) {
		super(status, exception_code, params);
	}

	public static LoginException NO_ACCOUNT_FOUND() {
		return new LoginException(HttpStatus.BAD_REQUEST, "ACC_NO_FOUND",
				RuteSuperException.EMPTY_PARAM);
	}

	public static LoginException PASSWORD_INCORRECT() {
		return new LoginException(HttpStatus.BAD_REQUEST, "ACC_PASSWORD_INCORRECT",
				RuteSuperException.EMPTY_PARAM);
	}

	public static LoginException UNKNOWN() {
		return new LoginException(HttpStatus.BAD_REQUEST, "UNKNOWN", RuteSuperException.EMPTY_PARAM);
	}

	public static LoginException NOT_LOGGED_IN() {
		return new LoginException(HttpStatus.BAD_REQUEST, "LOGIN_NOT_LOGGED",
				RuteSuperException.EMPTY_PARAM);
	}
}
