package com.expensetracker.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.expensetracker.Dto.UserRegisterRequest;
import com.expensetracker.Service.UserRegistrationService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/registration")
public class UserRegistrationController {
    
    @Autowired
    private UserRegistrationService userRegistrationService;

    @PostMapping("/details")
    public ResponseEntity<?> GetUserRegistrationDetails(@Valid @RequestBody UserRegisterRequest request){
    
    Boolean response = userRegistrationService.GetUserRegistrationDetails(request);
    return ResponseEntity.ok(response);
} 

}
