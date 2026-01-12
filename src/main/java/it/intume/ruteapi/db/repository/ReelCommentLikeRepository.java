package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.db.entity.ReelComment;
import it.intume.ruteapi.db.entity.ReelCommentLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReelCommentLikeRepository extends JpaRepository<ReelCommentLike, Long> {
    Optional<ReelCommentLike> findByReelCommentNoAndUserNo(ReelComment reelCommentNo, AppUser userNo);
}
