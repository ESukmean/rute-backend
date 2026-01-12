package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.AppUser;
import it.intume.ruteapi.db.entity.Route;
import it.intume.ruteapi.db.entity.RouteMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RouteMemberRepository extends JpaRepository<RouteMember, Long> {
    List<RouteMember> findByRouteNo(Route routeNo);

    Optional<RouteMember> findByRouteNoAndUserNo(Route routeNo, AppUser userNo);
}
