package com.expensetracker.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.expensetracker.Dto.GetVarifyOtpDetails;
import com.expensetracker.Entity.ForgetPassword;
import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.InvalidOtpException;
import com.expensetracker.Exceptions.OtpExpiredException;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.ForgetPasswordRepository;
import com.expensetracker.Repository.UserRepository;

@Service
public class VarifyOtpService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ForgetPasswordRepository forgetPasswordRepository;

    public Boolean varifyOtp(GetVarifyOtpDetails request) {

        Optional<Users> userEmail = userRepository.findByEmailAndIsActiveTrue(request.getEmail());

        if (userEmail.isEmpty()) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Users user = userEmail.get();
        Optional<ForgetPassword> validUser = forgetPasswordRepository.findTopByUserIdOrderByIdDesc(user.getId());

        if (validUser.isEmpty()) {
            throw new UserNotFoundException("User is Not Found!");
        }

        ForgetPassword otpRecord = validUser.get();

        // for check otp is expire or not
        if (otpRecord.getExpirationTime().isBefore(LocalDateTime.now())) {
            throw new OtpExpiredException("Otp is Expired");
        }

        String combinedOtp = request.getOtpNumber1() + request.getOtpNumber2() + request.getOtpNumber3()
                + request.getOtpNumber4();
        // for check otp is valid or invalid
        if (!otpRecord.getOtp().equals(combinedOtp)) {
            throw new InvalidOtpException("Invalid OTP");
        }

        if (otpRecord.isUsed() == true) {
            throw new InvalidOtpException("Otp is Already Used!");
        }

        if (otpRecord.isVerified() == true) {
            throw new InvalidOtpException("Otp is already Verified!");
        }

        otpRecord.setVerified(true);
        otpRecord.setUsed(true);
        forgetPasswordRepository.save(otpRecord);

        return true;

    }
}
