package com.expensetracker.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.expensetracker.Dto.UserRegisterRequest;
import com.expensetracker.Entity.Users;
import com.expensetracker.Repository.UserRepository;
import com.expensetracker.Utils.ValidationUtil;


@Service
public class UserRegistrationService {

    @Autowired
    private UserRepository userRepository;
    
    public Boolean GetUserRegistrationDetails(UserRegisterRequest request){

        // ============ 1. Validate input ============
        ValidationUtil.validateFields(request.getName(), "userName");
        ValidationUtil.validateFields(request.getEmail(), "Email");
        ValidationUtil.validateFields(request.getPassword(), "Password");
        ValidationUtil.validateFields(request.getPhone(), "Phone");
        ValidationUtil.validateFields(request.getCountryCode(), "countryCode");

        ValidationUtil.validateEmailFormat(request.getEmail());
        ValidationUtil.validatePopularEmail(request.getEmail());
        ValidationUtil.checkPasswordStrength(request.getPassword());
        ValidationUtil.validatePhoneNumber(request.getCountryCode(), request.getPhone());
        
        // ============ 3. Save user ============
        Users user = new Users();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
            
        // Store Hashed Password
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setPassword(encoder.encode(request.getPassword()));

        user.setPhone(request.getPhone());
        user.setCountryCode(request.getCountryCode());
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        return true;

    }


}
