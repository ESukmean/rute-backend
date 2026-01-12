package it.intume.ruteapi.service;

import it.intume.ruteapi.config.security.AuthHelper;
import it.intume.ruteapi.db.repository.*;
import it.intume.ruteapi.dto.user.MySavesResponse;
import it.intume.ruteapi.dto.user.ProfileImageResponse;
import it.intume.ruteapi.dto.user.UpdateProfileRequest;
import it.intume.ruteapi.dto.common.UpdateResponse;
import it.intume.ruteapi.dto.user.UserResponse;
import it.intume.ruteapi.dto.reel.ReelResponse;
import it.intume.ruteapi.dto.route.RouteResponse;
import it.intume.ruteapi.dto.user.MyLikesResponse;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final AppUserRepository appUserRepository;
    private final UserProfileRepository userProfileRepository;
    private final ReelRepository reelRepository;
    private final RouteRepository routeRepository;
    private final ReelLikeRepository reelLikeRepository;
    private final RouteLikeRepository routeLikeRepository;
    private final RouteSaveRepository routeSaveRepository;

    public UserService(AppUserRepository appUserRepository, UserProfileRepository userProfileRepository, ReelRepository reelRepository, RouteRepository routeRepository, ReelLikeRepository reelLikeRepository, RouteLikeRepository routeLikeRepository, RouteSaveRepository routeSaveRepository) {
        this.appUserRepository = appUserRepository;
        this.userProfileRepository = userProfileRepository;
        this.reelRepository = reelRepository;
        this.routeRepository = routeRepository;
        this.reelLikeRepository = reelLikeRepository;
        this.routeLikeRepository = routeLikeRepository;
        this.routeSaveRepository = routeSaveRepository;
    }

    public UserResponse getUser(Long userNo) {
        return null;
    }

    public ReelResponse getUserReels(Long userNo) {
        return null;
    }

    public RouteResponse getUserRoutes(Long userNo) {
        return null;
    }

    public UserResponse getMe() {
        return null;
    }

    public MyLikesResponse getMyLikes() {
        return null;
    }

    public MySavesResponse getMySaves() {
        return null;
    }

    public UpdateResponse updateProfile(UpdateProfileRequest request) {
        return null;
    }

    public ProfileImageResponse uploadProfileImage() {
        return null;
    }
}
