package com.expensetracker.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.UserRepository;

@Service
public class GetUserDetailsService {
    
    @Autowired
    private UserRepository userRepository;

    public Optional<Users> getUserDetails(Long userId){

        if (userId == null) {
            throw new UserNotFoundException("User Id is not Found!");
        }

        return userRepository.findByIdAndIsActiveTrue(userId);

    }

}
