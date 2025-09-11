package com.expensetracker.Utils;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.expensetracker.Entity.AccessTokens;
import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.InvalidTokenException;
import com.expensetracker.Exceptions.TokenExpiredException;
import com.expensetracker.Exceptions.TokenNotFoundException;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.AccessTokensRepository;
import com.expensetracker.Repository.UserRepository;

@Component
public class JwtTokenValidation {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AccessTokensRepository accessTokensRepository;

    @Autowired
    private UserRepository userRepository;

    public Long isAccessTokenValid(String authorizationHeader) {

        // Check if the authorization header is empty or doesn't have 'Bearer ' prefix
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
              throw new TokenNotFoundException("Access token is not found or invalid format!");
        }

        // Extract the token from the header (after the 'Bearer ' prefix)
        String accessToken = authorizationHeader.substring(7);

        if (accessToken.isEmpty()) {
             throw new TokenNotFoundException("Token is missing");
        }

        // Validate token format and expiration
        if (!jwtUtil.validateToken(accessToken)) {
           throw new InvalidTokenException("Invalid token");
        }

        // Extract email from the token
        String email = jwtUtil.extractEmail(accessToken);

        // Check if the user exists in the repository
        Optional<Users> existingUser = userRepository.findByEmailAndIsActiveTrue(email);
        if (existingUser.isEmpty()) {
            throw new UserNotFoundException("User not found!");
        }

        // Check if the access token exists in the repository
        Optional<AccessTokens> storedAccessTokens = accessTokensRepository
                .findByAccessTokenAndIsActiveTrue(accessToken);
        if (storedAccessTokens.isEmpty()) {
            throw new TokenNotFoundException("Access token not found in database!");
        }

        AccessTokens accessTokenInfo = storedAccessTokens.get();

        // Check if the token has expired (use your JWT utility or custom expiration
        // logic)
        if (accessTokenInfo.getExpiresAt().isBefore(LocalDateTime.now())) {
           throw new TokenExpiredException("Token has expired");
        }

        if (accessTokenInfo.isActive() == false) {
            throw new RuntimeException("Access Token is deleted please login!");
        }

        Long userId = accessTokenInfo.getUserId();

        // If all checks pass, return true
        return userId;

    }
}
