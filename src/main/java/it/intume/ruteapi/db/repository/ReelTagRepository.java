package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.ReelTag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReelTagRepository extends JpaRepository<ReelTag, Long> {
    List<ReelTag> findByReelNo(Long reelNo);
}
