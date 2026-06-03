package ru.kata.spring.boot_security.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kata.spring.boot_security.demo.model.UserSession;

public interface UserSessionRepository extends JpaRepository<UserSession, Long> {
    boolean existsByToken(String token);

    void deleteUserSessionByToken(String token);
}
