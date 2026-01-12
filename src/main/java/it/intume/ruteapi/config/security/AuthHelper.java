package it.intume.ruteapi.config.security;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.exception.auth.ApiKeyException;
import org.springframework.stereotype.Component;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

public class AuthHelper {
    public static AppUser getCurrentUser() {
        var attributes = RequestContextHolder.getRequestAttributes();

        var user = (AppUser)attributes.getAttribute(LoginHeaderFilter.CURRENT_USER_ATTRIBUTE, RequestAttributes.SCOPE_REQUEST);
        if (user == null) {
            throw ApiKeyException.NO_APIKEY_PROVIDED();
        }

		return user;
	}

    public boolean isAuthenticated() {
        return getCurrentUser() != null;
    }
}
