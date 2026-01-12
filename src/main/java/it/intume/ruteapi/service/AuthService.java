package it.intume.ruteapi.service;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.db.entity.UserProfile;
import it.intume.ruteapi.db.repository.AppUserRepository;
import it.intume.ruteapi.db.repository.UserProfileRepository;
import it.intume.ruteapi.dto.auth.AuthResponse;
import it.intume.ruteapi.dto.auth.RegisterRequest;
import it.intume.ruteapi.dto.auth.LoginRequest;
import it.intume.ruteapi.dto.user.UserResponse;
import it.intume.ruteapi.dto.auth.WithdrawResponse;
import it.intume.ruteapi.dto.auth.WithdrawRequest;
import it.intume.ruteapi.exception.auth.LoginException;
import it.intume.ruteapi.exception.auth.RegisterException;
import jakarta.persistence.EntityManager;
import jakarta.transaction.TransactionManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AppUserRepository appUserRepository;
    private final UserProfileRepository userProfileRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        request = request.encryptPassword(passwordEncoder);

        try {
            var uid = appUserRepository.save(AppUser.from(request));
            var profile = userProfileRepository.saveAndFlush(UserProfile.from(uid, request));

            return new AuthResponse(uid.getId(), profile.getNickname(), null);
        } catch (Exception e) {
            if (e.getCause().getMessage().contains("duplicate")) {
                throw RegisterException.DUPLICATED();
            }
        }

        throw RegisterException.UNKNOWN();
    }

    // 제대로 가면 세션 저장 + spring Security 연동을 해야하지만 시간이 없어서 대충함.
    public AuthResponse login(LoginRequest request) {
        var user = userProfileRepository.findByLgnEmail(request.email());
        if (user.isEmpty()) {
            throw LoginException.NO_ACCOUNT_FOUND();
        }

        var userEntity = user.get();
        if (!userEntity.getPasswordHash().equals(passwordEncoder.encode(request.password()))) {
            throw LoginException.PASSWORD_INCORRECT();
        }

        return AuthResponse.from(userEntity);
    }
    public AuthResponse getUserInfo(AppUser target) {
        var user = userProfileRepository.findById(target.getId());
        if (user.isEmpty()) {
            throw LoginException.NO_ACCOUNT_FOUND();
        }

        var userEntity = user.get();
        return AuthResponse.from(userEntity);
    }

    public WithdrawResponse withdraw(AppUser targetUser) {
        try {
            userProfileRepository.delete(userProfileRepository.getReferenceById(targetUser.getId()));
        } catch (Exception e) {
            return new WithdrawResponse(targetUser.getId(), false);
        }

        return new WithdrawResponse(targetUser.getId(), true);
    }
}
