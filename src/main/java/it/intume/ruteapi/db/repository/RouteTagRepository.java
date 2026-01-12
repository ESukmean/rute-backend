package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.RouteTag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RouteTagRepository extends JpaRepository<RouteTag, Long> {
    List<RouteTag> findByRouteNo(Long routeNo);
}
