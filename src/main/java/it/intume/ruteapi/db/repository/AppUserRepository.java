package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
}
