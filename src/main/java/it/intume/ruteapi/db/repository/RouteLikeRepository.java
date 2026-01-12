package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.db.entity.Route;
import it.intume.ruteapi.db.entity.RouteLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RouteLikeRepository extends JpaRepository<RouteLike, Long> {
    Optional<RouteLike> findByRouteNoAndUserNo(Route routeNo, AppUser userNo);

    long countByRouteNo(Route routeNo);
}
