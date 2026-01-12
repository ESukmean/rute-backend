package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.db.entity.Route;
import it.intume.ruteapi.db.entity.RouteSave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RouteSaveRepository extends JpaRepository<RouteSave, Long> {
    Optional<RouteSave> findByRouteNoAndUserNo(Route routeNo, AppUser userNo);
}
