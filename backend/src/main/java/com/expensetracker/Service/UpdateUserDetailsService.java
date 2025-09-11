package com.expensetracker.Service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.expensetracker.Dto.UserRegisterRequest;
import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.UserRepository;
import com.expensetracker.Utils.ValidationUtil;

@Service
public class UpdateUserDetailsService {

    @Autowired
    private UserRepository userRepository;

    public Boolean updateUserDetails(Long userId, UserRegisterRequest request) {

        if (userId == null) {
            throw new UserNotFoundException("userId is Not Found!");
        }

        Optional<Users> existingUser = userRepository.findByIdAndIsActiveTrue(userId);

        if (existingUser.isPresent()) {

            // ============ 1. Validate input ============
            ValidationUtil.validateFields(request.getName(), "userName");
            ValidationUtil.validateFields(request.getEmail(), "Email");
            ValidationUtil.validateFields(request.getPhone(), "Phone");
            ValidationUtil.validateFields(request.getCountryCode(), "countryCode");

            ValidationUtil.validateEmailFormat(request.getEmail());
            ValidationUtil.validatePopularEmail(request.getEmail());
            ValidationUtil.validatePhoneNumber(request.getCountryCode(), request.getPhone());

            Users user = existingUser.get();

            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setCountryCode(request.getCountryCode());
            user.setPhone(request.getPhone());
            userRepository.save(user);
            return true;
        }

        return false;

    }

}
