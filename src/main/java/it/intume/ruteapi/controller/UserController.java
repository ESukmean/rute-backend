package it.intume.ruteapi.controller;

import it.intume.ruteapi.dto.GlobalResponse;
import it.intume.ruteapi.dto.user.UserResponse;
import it.intume.ruteapi.dto.reel.ReelResponse;
import it.intume.ruteapi.dto.route.RouteResponse;
import it.intume.ruteapi.dto.user.MyLikesResponse;
import it.intume.ruteapi.dto.user.MySavesResponse;
import it.intume.ruteapi.dto.common.UpdateResponse;
import it.intume.ruteapi.dto.user.UpdateProfileRequest;
import it.intume.ruteapi.dto.user.ProfileImageResponse;
import it.intume.ruteapi.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{user_no}")
    public GlobalResponse<UserResponse> getUser(@PathVariable("user_no") Long userNo) {
        return GlobalResponse.success(userService.getUser(userNo));
    }

    @GetMapping("/{user_no}/reels")
    public GlobalResponse<ReelResponse> getUserReels(@PathVariable("user_no") Long userNo) {
        return GlobalResponse.success(userService.getUserReels(userNo));
    }

    @GetMapping("/{user_no}/routes")
    public GlobalResponse<RouteResponse> getUserRoutes(@PathVariable("user_no") Long userNo) {
        return GlobalResponse.success(userService.getUserRoutes(userNo));
    }

    @GetMapping("/me")
    public GlobalResponse<UserResponse> getMe() {
        return GlobalResponse.success(userService.getMe());
    }

    @GetMapping("/me/likes")
    public GlobalResponse<MyLikesResponse> getMyLikes() {
        return GlobalResponse.success(userService.getMyLikes());
    }

    @GetMapping("/me/saves")
    public GlobalResponse<MySavesResponse> getMySaves() {
        return GlobalResponse.success(userService.getMySaves());
    }

    @PatchMapping("/me/profile")
    public GlobalResponse<UpdateResponse> updateProfile(@RequestBody UpdateProfileRequest request) {
        return GlobalResponse.success(userService.updateProfile(request));
    }

    @PutMapping("/me/profile-image")
    public GlobalResponse<ProfileImageResponse> uploadProfileImage() {
        return GlobalResponse.success(userService.uploadProfileImage());
    }
}
