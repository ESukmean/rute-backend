package it.intume.ruteapi.db.repository;

import it.intume.ruteapi.db.entity.UserProfile;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    Optional<UserProfile> findByLgnEmail(String lgnEmail);
    Optional<UserProfile> findByNickname(String nickname);
}
