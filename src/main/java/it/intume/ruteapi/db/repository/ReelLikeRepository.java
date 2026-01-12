package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.db.entity.Reel;
import it.intume.ruteapi.db.entity.ReelLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReelLikeRepository extends JpaRepository<ReelLike, Long> {
    Optional<ReelLike> findByReelNoAndUserNo(Reel reelNo, AppUser userNo);

    long countByReelNo(Reel reelNo);
}
