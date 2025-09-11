package com.expensetracker.Utils;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.expensetracker.Entity.AccessTokens;
import com.expensetracker.Entity.RefreshTokens;
import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.AccessTokensRepository;
import com.expensetracker.Repository.RefreshTokensRepository;
import com.expensetracker.Repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RefreshTokensRepository refreshTokensRepository;

    @Autowired
    private AccessTokensRepository accessTokensRepository;

    private static final String SECRET = "y7K8nA2bT5xL9wQ3gV1pZ6sM4dF0jXCRN8YBqPWHUoE=";
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET.getBytes());

    // Generate RefreshToken
    public String generateRefreshToken(String email) {

        Optional<Users> findUser = userRepository.findByEmailAndIsActiveTrue(email);

        if (findUser.isEmpty()) {
            throw new UserNotFoundException("User not found with email in RefreshToken: " + email);
        }

        String jwtRefreshToken = Jwts.builder()
                .setSubject(email)
                .setId(UUID.randomUUID().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000)) // 7 days expiry
                .signWith(SECRET_KEY)
                .compact();

        Users user = findUser.get();

        // Check if a token already exists for this user
        Optional<RefreshTokens> existingToken = refreshTokensRepository.findByUserIdAndIsActiveTrue(user.getId());

        RefreshTokens tokens;

        if (existingToken.isPresent()) {
            tokens = existingToken.get();
        } else {
            tokens = new RefreshTokens();
            tokens.setUserId(user.getId());
        }

        tokens.setRefreshToken(jwtRefreshToken);
        tokens.setCreatedAt(LocalDateTime.now());
        tokens.setExpiresAt(LocalDateTime.now().plusDays(7));

        refreshTokensRepository.save(tokens);

        return jwtRefreshToken;
    }

    // Generate Access Token (valid for 1 hour)
    public String generateAccessToken(String email) {

        String jwtAccessToken = Jwts.builder()
                .setSubject(email)
                .setId(UUID.randomUUID().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 60 * 60 * 1000)) // 1 hour expiry
                .signWith(SECRET_KEY)
                .compact();

        Optional<Users> findUser = userRepository.findByEmailAndIsActiveTrue(email);

        if (findUser.isEmpty()) {
            throw new UserNotFoundException("User not found with email in AccessToken: " + email);
        }

        Users user = findUser.get();

        Optional<AccessTokens> existingToken = accessTokensRepository.findByUserIdAndIsActiveTrue(user.getId());

        AccessTokens tokens;
        if (existingToken.isPresent()) {
            tokens = existingToken.get();
        } else {
            tokens = new AccessTokens();
            tokens.setUserId(user.getId());
        }

        tokens.setAccessToken(jwtAccessToken);
        tokens.setCreatedAt(LocalDateTime.now());
        tokens.setExpiresAt(LocalDateTime.now().plusDays(7));

        accessTokensRepository.save(tokens);
        return jwtAccessToken;
    }

    // Validate Refresh Token and Generate a New Access Token
    public String refreshAccessToken(String refreshToken) {

         try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(refreshToken)
                    .getBody();

            String email = claims.getSubject();

            // Verify refresh token exists in the database
            Optional<RefreshTokens> storedToken = refreshTokensRepository.findByRefreshTokenAndIsActiveTrue(refreshToken);
            if (storedToken.isPresent()) {
                return generateAccessToken(email); // Generate new access token
            }
        } catch (Exception e) {
            return null; // Invalid or expired refresh token
        }
        return null;


    }

    // Extract Email from Token
    public String extractEmail(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // Validate Token
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
