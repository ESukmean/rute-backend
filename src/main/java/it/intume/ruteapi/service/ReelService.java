package it.intume.ruteapi.service;

import it.intume.ruteapi.db.repository.*;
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
import org.springframework.stereotype.Service;

@Service
public class ReelService {

    private final ReelRepository reelRepository;
    private final ReelLikeRepository reelLikeRepository;
    private final ReelCommentRepository reelCommentRepository;
    private final ReelCommentLikeRepository reelCommentLikeRepository;
    private final ReelTagRepository reelTagRepository;
    private final PoiRefRepository poiRefRepository;

    public ReelService(ReelRepository reelRepository, ReelLikeRepository reelLikeRepository, ReelCommentRepository reelCommentRepository, ReelCommentLikeRepository reelCommentLikeRepository, ReelTagRepository reelTagRepository, PoiRefRepository poiRefRepository) {
        this.reelRepository = reelRepository;
        this.reelLikeRepository = reelLikeRepository;
        this.reelCommentRepository = reelCommentRepository;
        this.reelCommentLikeRepository = reelCommentLikeRepository;
        this.reelTagRepository = reelTagRepository;
        this.poiRefRepository = poiRefRepository;
    }

    public UploadResponse upload() {
        return null;
    }

    public CreateReelResponse createReel(CreateReelRequest request) {
        return null;
    }

    public ReelResponse getReels() {
        return null;
    }

    public ReelResponse getReel(Long reelNo) {
        return null;
    }

    public UpdateResponse updateReel(Long reelNo, UpdateReelRequest request) {
        return null;
    }

    public DeleteResponse deleteReel(Long reelNo) {
        return null;
    }

    public LikeResponse likeReel(Long reelNo) {
        return null;
    }

    public LikeResponse unlikeReel(Long reelNo) {
        return null;
    }

    public CommentResponse getComments(Long reelNo) {
        return null;
    }

    public CreateCommentResponse createComment(Long reelNo, CreateCommentRequest request) {
        return null;
    }

    public DeleteResponse deleteComment(Long reelNo, Long commentNo) {
        return null;
    }

    public LikeResponse likeComment(Long reelNo, Long commentNo) {
        return null;
    }

    public LikeResponse unlikeComment(Long reelNo, Long commentNo) {
        return null;
    }
}
