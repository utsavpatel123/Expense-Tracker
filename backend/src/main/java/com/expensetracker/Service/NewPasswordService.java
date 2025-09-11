package com.expensetracker.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.expensetracker.Dto.GetPasswordDetails;
import com.expensetracker.Entity.ForgetPassword;
import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.InvalidOtpException;
import com.expensetracker.Exceptions.PasswordNotMatchException;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.ForgetPasswordRepository;
import com.expensetracker.Repository.UserRepository;
import com.expensetracker.Utils.ValidationUtil;

@Service
public class NewPasswordService {
    
     @Autowired
    private UserRepository userRepository;

    @Autowired
    private ForgetPasswordRepository forgetPasswordRepository;


    public Boolean getPassword(GetPasswordDetails request) {


        ValidationUtil.validateFields(request.getEmail(), "Email");
        ValidationUtil.validateFields(request.getNewPassword(), "New Password");
        ValidationUtil.validateFields(request.getConfirmPassword(), "Conform Password");
        ValidationUtil.checkPasswordStrength(request.getNewPassword());
        ValidationUtil.validatePopularEmail(request.getEmail());
        ValidationUtil.validateEmailFormat(request.getEmail());

        // for check password and conform password is match or not
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new PasswordNotMatchException("Passwords do not match");
        }

        // for check user is exist or not
        Optional<Users> user = userRepository.findByEmailAndIsActiveTrue(request.getEmail());
        if (user.isEmpty()) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Users userDetails = user.get();
        Optional<ForgetPassword> otpRecordOpt = forgetPasswordRepository
                .findTopByUserIdOrderByIdDesc(userDetails.getId());

        // for check in forget password table userId is exist or not
        if (otpRecordOpt.isEmpty()) {
           throw new UserNotFoundException("User is Not Found!");
        }

         ForgetPassword otpRecord = otpRecordOpt.get();

        // for check in forget password table varified fields is true or false
        if (!otpRecord.isVerified()) {
            throw new InvalidOtpException("Otp is Not Varified!");
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        userDetails.setPassword(encoder.encode(request.getNewPassword()));
        userRepository.save(userDetails);

        return true;
    }
}
