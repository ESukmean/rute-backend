package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.Reel;
import it.intume.ruteapi.db.entity.ReelComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReelCommentRepository extends JpaRepository<ReelComment, Long> {
    List<ReelComment> findByReelNo(Reel reelNo);
}
