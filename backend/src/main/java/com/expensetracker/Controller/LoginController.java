package com.expensetracker.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.Dto.GetLoginDetails;
import com.expensetracker.Service.LoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginUser(@Valid @RequestBody GetLoginDetails getLoginDetails) {
        Map<String, Object> response = loginService.checkUserLogin(getLoginDetails);
        return ResponseEntity.ok(response);
    }

}
