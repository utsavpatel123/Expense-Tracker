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
import com.expensetracker.Dto.GetTransactionDetails;
import com.expensetracker.Entity.Transactions;
import com.expensetracker.Service.TransactionService;
import com.expensetracker.Utils.JwtTokenValidation;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private JwtTokenValidation jwtTokenValidation;
    
    // Add Transaction
    @PostMapping("/add")
    public ResponseEntity<Boolean> addTransaction(@Valid @RequestBody GetTransactionDetails request,  @RequestHeader("Authorization") String authHeader) {

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = transactionService.addTransactionDetails(request, userId);
        return ResponseEntity.ok(response);
    }

    // Get Transaction
    @GetMapping("/get")
    public ResponseEntity<List<Transactions>> getTransaction(@RequestHeader("Authorization") String authHeader) {

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        List<Transactions> response = transactionService.getTransactionDetails(userId);
        return ResponseEntity.ok(response);
    }

    // Update Transaction
    @PutMapping("/update")
    public ResponseEntity<Boolean> updateTransaction(@Valid @RequestBody GetTransactionDetails request, @RequestHeader("Authorization") String authHeader) {

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = transactionService.updateTransaction(request,userId);
        return ResponseEntity.ok(response);
    }

    // Delete Transaction
    @DeleteMapping("/delete")
    public ResponseEntity<Boolean> deleteTransaction(@RequestParam  Long id, @RequestHeader("Authorization") String authHeader) {

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = transactionService.deleteTransaction(id,userId);
        return ResponseEntity.ok(response);
    }




}
