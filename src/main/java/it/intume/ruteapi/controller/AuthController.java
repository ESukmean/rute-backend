package it.intume.ruteapi.controller;

import it.intume.ruteapi.config.security.AuthHelper;
import it.intume.ruteapi.dto.GlobalResponse;
import it.intume.ruteapi.dto.auth.AuthResponse;
import it.intume.ruteapi.dto.auth.RegisterRequest;
import it.intume.ruteapi.dto.auth.LoginRequest;
import it.intume.ruteapi.dto.user.UserResponse;
import it.intume.ruteapi.dto.auth.WithdrawResponse;
import it.intume.ruteapi.dto.auth.WithdrawRequest;
import it.intume.ruteapi.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/me")
    public AuthResponse me() {
        var user = AuthHelper.getCurrentUser();

        return authService.getUserInfo(user);
    }

    @PostMapping("/withdraw")
    public WithdrawResponse withdraw(@RequestBody WithdrawRequest request) {
        return authService.withdraw(AuthHelper.getCurrentUser());
    }
}
