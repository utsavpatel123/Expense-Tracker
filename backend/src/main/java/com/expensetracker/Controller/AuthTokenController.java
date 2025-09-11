package com.expensetracker.Controller;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.expensetracker.Dto.GetToken;
import com.expensetracker.Entity.RefreshTokens;
import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.InvalidTokenException;
import com.expensetracker.Exceptions.TokenExpiredException;
import com.expensetracker.Exceptions.TokenNotFoundException;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.RefreshTokensRepository;
import com.expensetracker.Repository.UserRepository;
import com.expensetracker.Utils.JwtUtil;

@RestController
@RequestMapping("api/generate")
public class AuthTokenController {

@Autowired    
private JwtUtil jwtUtil;

@Autowired
private RefreshTokensRepository refreshTokensRepository;

@Autowired
private UserRepository userRepository;

    @PostMapping("/accessrefreshtoken")
    public ResponseEntity<Map<String, String>> generateToken(@RequestBody GetToken request){


          String refreshToken = request.getRefreshToken();

          if (refreshToken == null || refreshToken.isEmpty()) {
            throw new TokenNotFoundException("Refresh token is not found or invalid format!");
        }

          // Validate the refresh token format and integrity
          if (!jwtUtil.validateToken(refreshToken)) {
            throw new InvalidTokenException("Invalid token");
        }
        
        // Validate the refresh token
        Optional<RefreshTokens> storedToken = refreshTokensRepository.findByRefreshTokenAndIsActiveTrue(refreshToken);
        
        if (storedToken.isEmpty()) {
            throw new TokenNotFoundException("Invalid refresh token");
        }

        RefreshTokens existingRefreshTokens = storedToken.get();

        // check refreshToken is valid or not
        if(existingRefreshTokens.getExpiresAt().isBefore(LocalDateTime.now())){
               throw new TokenExpiredException("Token has expired");
        }

        if(existingRefreshTokens.isActive() == false){
            throw new RuntimeException("Refresh Token is deleted please login!");
        }
        
        // Extract email from refresh token
        String email = jwtUtil.extractEmail(refreshToken);
        
        // Find the user associated with the email
        Optional<Users> userOptional = userRepository.findByEmailAndIsActiveTrue(email);
        if (userOptional.isEmpty()) {
            throw new UserNotFoundException("User not found!");
        }
        
        String newAccessToken = jwtUtil.refreshAccessToken(refreshToken);
        return ResponseEntity.ok(Map.of(
            "accessToken", newAccessToken
        ));

     }
      
}
