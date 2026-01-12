package it.intume.ruteapi.controller;

import it.intume.ruteapi.dto.GlobalResponse;
import it.intume.ruteapi.dto.common.UploadResponse;
import it.intume.ruteapi.dto.reel.CreateReelResponse;
import it.intume.ruteapi.dto.reel.CreateReelRequest;
import it.intume.ruteapi.dto.reel.ReelResponse;
import it.intume.ruteapi.dto.common.UpdateResponse;
import it.intume.ruteapi.dto.reel.UpdateReelRequest;
import it.intume.ruteapi.dto.common.DeleteResponse;
import it.intume.ruteapi.dto.common.LikeResponse;
import it.intume.ruteapi.dto.reel.CommentResponse;
import it.intume.ruteapi.dto.reel.CreateCommentResponse;
import it.intume.ruteapi.dto.reel.CreateCommentRequest;
import it.intume.ruteapi.service.ReelService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reels")
public class ReelController {

    private final ReelService reelService;

    public ReelController(ReelService reelService) {
        this.reelService = reelService;
    }

    @PutMapping("/upload")
    public GlobalResponse<UploadResponse> upload() {
        return GlobalResponse.success(reelService.upload());
    }

    @PostMapping
    public GlobalResponse<CreateReelResponse> createReel(@RequestBody CreateReelRequest request) {
        return GlobalResponse.success(reelService.createReel(request));
    }

    @GetMapping
    public GlobalResponse<ReelResponse> getReels() {
        return GlobalResponse.success(reelService.getReels());
    }

    @GetMapping("/{reel_no}")
    public GlobalResponse<ReelResponse> getReel(@PathVariable("reel_no") Long reelNo) {
        return GlobalResponse.success(reelService.getReel(reelNo));
    }

    @PatchMapping("/{reel_no}")
    public GlobalResponse<UpdateResponse> updateReel(@PathVariable("reel_no") Long reelNo, @RequestBody UpdateReelRequest request) {
        return GlobalResponse.success(reelService.updateReel(reelNo, request));
    }

    @DeleteMapping("/{reel_no}")
    public GlobalResponse<DeleteResponse> deleteReel(@PathVariable("reel_no") Long reelNo) {
        return GlobalResponse.success(reelService.deleteReel(reelNo));
    }

    @PostMapping("/{reel_no}/like")
    public GlobalResponse<LikeResponse> likeReel(@PathVariable("reel_no") Long reelNo) {
        return GlobalResponse.success(reelService.likeReel(reelNo));
    }

    @DeleteMapping("/{reel_no}/like")
    public GlobalResponse<LikeResponse> unlikeReel(@PathVariable("reel_no") Long reelNo) {
        return GlobalResponse.success(reelService.unlikeReel(reelNo));
    }

    @GetMapping("/{reel_no}/comments")
    public GlobalResponse<CommentResponse> getComments(@PathVariable("reel_no") Long reelNo) {
        return GlobalResponse.success(reelService.getComments(reelNo));
    }

    @PostMapping("/{reel_no}/comments")
    public GlobalResponse<CreateCommentResponse> createComment(@PathVariable("reel_no") Long reelNo, @RequestBody CreateCommentRequest request) {
        return GlobalResponse.success(reelService.createComment(reelNo, request));
    }

    @DeleteMapping("/{reel_no}/comments/{comment_no}")
    public GlobalResponse<DeleteResponse> deleteComment(@PathVariable("reel_no") Long reelNo, @PathVariable("comment_no") Long commentNo) {
        return GlobalResponse.success(reelService.deleteComment(reelNo, commentNo));
    }

    @PostMapping("/{reel_no}/comments/{comment_no}/like")
    public GlobalResponse<LikeResponse> likeComment(@PathVariable("reel_no") Long reelNo, @PathVariable("comment_no") Long commentNo) {
        return GlobalResponse.success(reelService.likeComment(reelNo, commentNo));
    }

    @DeleteMapping("/{reel_no}/comments/{comment_no}/like")
    public GlobalResponse<LikeResponse> unlikeComment(@PathVariable("reel_no") Long reelNo, @PathVariable("comment_no") Long commentNo) {
        return GlobalResponse.success(reelService.unlikeComment(reelNo, commentNo));
    }
}
