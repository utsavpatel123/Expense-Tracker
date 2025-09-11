package com.expensetracker.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.expensetracker.Dto.GetLoginDetails;
import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.InvalidCredentialsException;
import com.expensetracker.Exceptions.TokenGenerationException;
import com.expensetracker.Repository.UserRepository;
import com.expensetracker.Utils.JwtUtil;
import com.expensetracker.Utils.ValidationUtil;

@Service
public class LoginService {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private final PasswordEncoder encoder = new BCryptPasswordEncoder(); 

      public Map<String , Object> checkUserLogin(GetLoginDetails request) {

        ValidationUtil.validateFields(request.getEmail(), "Email");
        ValidationUtil.validateFields(request.getPassword(), "Password");
        ValidationUtil.validateEmailFormat(request.getEmail());
        ValidationUtil.validatePopularEmail(request.getEmail());
        ValidationUtil.checkPasswordStrength(request.getPassword());

        Optional<Users> loginOptional = userRepository.findByEmailAndIsActiveTrue(request.getEmail());

        if (loginOptional.isEmpty()) {
              throw new InvalidCredentialsException("Invalid email or password");
        }

        Users user = loginOptional.get();
        
        
        if (!encoder.matches(request.getPassword() , user.getPassword())) {
                throw new InvalidCredentialsException("Invalid email or password"); 
        }

       String generateRefreshToken = jwtUtil.generateRefreshToken(request.getEmail());

        if (generateRefreshToken == null) {
              throw new TokenGenerationException("Failed to create a RefreshToken");
        }

        String generateAccessToken = jwtUtil.generateAccessToken(request.getEmail());
    
        if (generateAccessToken == null) {
               throw new TokenGenerationException("Failed to create a AccessToken"); 
        }

        // Directly return data as a Map
        Map<String, Object> response = new HashMap<>();
        response.put("accessToken", generateAccessToken);
        response.put("refreshToken", generateRefreshToken);
        return response;

      }
}
