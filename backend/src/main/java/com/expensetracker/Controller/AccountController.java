package com.expensetracker.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.expensetracker.Dto.GetAccountDetails;
import com.expensetracker.Entity.Accounts;
import com.expensetracker.Service.AccountService;
import com.expensetracker.Utils.JwtTokenValidation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/account")
public class AccountController {
    
    @Autowired
    private AccountService accountService;

    @Autowired
    private JwtTokenValidation jwtTokenValidation;

    @PostMapping("/add")
    public ResponseEntity<Boolean> addAccountDetails(@Valid @RequestBody GetAccountDetails request, @RequestHeader("Authorization") String authHeader) {

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = accountService.addAccountDetails(request, userId);
        return ResponseEntity.ok(response);
    }

    // Get Account
    @GetMapping("/get")
    public ResponseEntity<List<Accounts>> getAccountDetails(@RequestHeader("Authorization") String authHeader){

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        List<Accounts> response = accountService.getAccountDetails(userId);
        return ResponseEntity.ok(response);
    }   

    // Update Account
    @PutMapping("/update")
    public ResponseEntity<Boolean> updateAccount(@RequestBody GetAccountDetails request, @RequestHeader("Authorization") String authHeader){

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = accountService.updateAccountDetails(request, userId);
        return ResponseEntity.ok(response);
    }

    // Delete Account
    @DeleteMapping("/delete")
    public ResponseEntity<Boolean> deleteAccount(@RequestParam Long id, @RequestHeader("Authorization") String authHeader){

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = accountService.deleteAccountDetails(id, userId);
        return ResponseEntity.ok(response);

    }

}