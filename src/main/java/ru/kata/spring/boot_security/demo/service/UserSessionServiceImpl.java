package ru.kata.spring.boot_security.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.model.UserSession;
import ru.kata.spring.boot_security.demo.repository.UserSessionRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserSessionServiceImpl implements UserSessionService{

    private final UserSessionRepository userSessionRepository;

    @Override
    @Transactional
    public void saveSession(String token, User user) {
        UserSession session = new UserSession();
        session.setToken(token);
        session.setUser(user);
        session.setExpiryDate(LocalDateTime.now().plusHours(2));
        userSessionRepository.save(session);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isSessionActive(String token) {
        return userSessionRepository.existsByToken(token);
    }

    @Override
    @Transactional
    public void deleteSession(String token) {
        userSessionRepository.deleteUserSessionByToken(token);
    }
}
