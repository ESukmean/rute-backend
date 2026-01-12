package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.Poi;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PoiRepository extends JpaRepository<Poi, Long> {
}

