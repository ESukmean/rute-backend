package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.PoiRef;
import it.intume.ruteapi.db.entity.Reel;
import it.intume.ruteapi.db.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PoiRefRepository extends JpaRepository<PoiRef, Long> {
    List<PoiRef> findByReelNo(Reel reelNo);

    List<PoiRef> findByRouteNo(Route routeNo);
}
