package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.db.entity.Reel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReelRepository extends JpaRepository<Reel, Long> {
    List<Reel> findByUserNo(AppUser userNo);
}
