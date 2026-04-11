package me.mason.jelloapi.repository;

import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    void deleteByUser(AppUser user);
}
