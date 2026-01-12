package it.intume.ruteapi.config.security;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.db.repository.AppUserRepository;
import it.intume.ruteapi.exception.auth.ApiKeyException;
import it.intume.ruteapi.exception.auth.LoginException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.hibernate.exception.AuthException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Component
public class LoginHeaderFilter extends OncePerRequestFilter {

    public static final String CURRENT_USER_ATTRIBUTE = "currentUser";

    @Autowired
    private AppUserRepository appUserRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String xApiKey = request.getHeader("X-API-KEY");

        if (xApiKey != null && !xApiKey.isEmpty()) {
            try {
                Long userId = Long.parseLong(xApiKey);
                Optional<AppUser> appUserOptional = appUserRepository.findById(userId);
                appUserOptional.ifPresent(appUser -> request.setAttribute(CURRENT_USER_ATTRIBUTE, appUser));
            } catch (NumberFormatException e) {
                logger.warn("Invalid X-API-KEY format: " + xApiKey);
                throw ApiKeyException.APIKEY_EXPIRED_OR_UNFOUND();
            }
        }
        filterChain.doFilter(request, response);
    }
}
