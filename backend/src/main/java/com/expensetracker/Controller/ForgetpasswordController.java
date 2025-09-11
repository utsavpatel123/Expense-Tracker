package com.expensetracker.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.expensetracker.Dto.GetForgetpasswordDetails;
import com.expensetracker.Dto.GetPasswordDetails;
import com.expensetracker.Dto.GetVarifyOtpDetails;
import com.expensetracker.Service.ForgetpasswordService;
import com.expensetracker.Service.NewPasswordService;
import com.expensetracker.Service.VarifyOtpService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api")
public class ForgetpasswordController {

    @Autowired
    private ForgetpasswordService forgetpasswordService;

    @Autowired
    private VarifyOtpService varifyOtpService;

    @Autowired
    private NewPasswordService newPasswordService;

    @PostMapping("/forgetpassword")
    public ResponseEntity<Boolean> getemail(@Valid @RequestBody GetForgetpasswordDetails request) {
        Boolean response = forgetpasswordService.checkEmail(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/verifyOtp")
    public ResponseEntity<Boolean> varifyOtp(@Valid @RequestBody GetVarifyOtpDetails request) {
        Boolean response = varifyOtpService.varifyOtp(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/newpassword")
    public ResponseEntity<Boolean> getPassword(@Valid @RequestBody GetPasswordDetails request) {
        Boolean response = newPasswordService.getPassword(request);
        return ResponseEntity.ok(response);
    }

}
