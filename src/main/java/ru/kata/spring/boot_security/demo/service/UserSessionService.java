package ru.kata.spring.boot_security.demo.service;

import ru.kata.spring.boot_security.demo.model.User;

public interface UserSessionService {

    void saveSession(String token, User user);

    boolean isSessionActive(String token);

    void deleteSession(String token);
}
