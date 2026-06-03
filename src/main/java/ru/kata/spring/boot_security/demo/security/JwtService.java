package ru.kata.spring.boot_security.demo.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.repository.UserSessionRepository;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class JwtService {

    private final JwtEncoder jwtEncoder;
    private final long expirationMs;
    private final UserSessionRepository userSessionRepository;

    public JwtService(JwtEncoder jwtEncoder, @Value("${app.jwt.expiration}") long expirationMs, UserSessionRepository userSessionRepository) {
        this.jwtEncoder = jwtEncoder;
        this.expirationMs = expirationMs;
        this.userSessionRepository = userSessionRepository;
    }

    public String generateToken(Authentication authentication) {
        Instant now = Instant.now();

        String scope = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(" "));

        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("self")
                .issuedAt(now)
                .expiresAt(now.plus(expirationMs, ChronoUnit.MILLIS))
                .subject(authentication.getName())
                .claim("userId", ((User) Objects.requireNonNull(authentication.getPrincipal())).getId())
                .claim("scope", scope)
                .build();

        return this
                .jwtEncoder
                .encode(
                        JwtEncoderParameters
                                .from(jwsHeader, claims))
                .getTokenValue();
    }

}
