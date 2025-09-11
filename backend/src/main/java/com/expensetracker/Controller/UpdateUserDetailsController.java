package com.expensetracker.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.expensetracker.Dto.UserRegisterRequest;
import com.expensetracker.Service.UpdateUserDetailsService;
import com.expensetracker.Utils.JwtTokenValidation;

@RestController
@RequestMapping("api/user")
public class UpdateUserDetailsController {
    
    @Autowired
    private UpdateUserDetailsService updateUserDetailsService;

    @Autowired
    private JwtTokenValidation jwtTokenValidation;

    @PutMapping("/update")
    public ResponseEntity<Boolean> updateUserDetails(@RequestBody UserRegisterRequest request, @RequestHeader("Authorization") String authHeader){

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = updateUserDetailsService.updateUserDetails(userId,request);

        return ResponseEntity.ok(response);



    }

}
