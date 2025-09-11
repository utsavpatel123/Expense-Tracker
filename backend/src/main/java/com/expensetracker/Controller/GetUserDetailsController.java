package com.expensetracker.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.Entity.Users;
import com.expensetracker.Service.GetUserDetailsService;
import com.expensetracker.Utils.JwtTokenValidation;

@RestController
@RequestMapping("api/user")
public class GetUserDetailsController {

    @Autowired
    private GetUserDetailsService getUserDetailsService;

    @Autowired
    private JwtTokenValidation jwtTokenValidation;
    

    @GetMapping("/get")
    public ResponseEntity<Optional<Users>> getUserDetails(@RequestHeader("Authorization") String authHeader){

            Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
            Optional<Users> response = getUserDetailsService.getUserDetails(userId);

        return ResponseEntity.ok(response);
    }

}
