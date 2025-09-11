package com.expensetracker.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.expensetracker.Dto.GetForgetpasswordDetails;
import com.expensetracker.Entity.ForgetPassword;
import com.expensetracker.Entity.Users;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.ForgetPasswordRepository;
import com.expensetracker.Repository.UserRepository;
import com.expensetracker.Utils.MailUtils;

@Service
public class ForgetpasswordService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MailUtils mailUtils;

    @Autowired
    private ForgetPasswordRepository forgetPasswordRepository;

    public Boolean checkEmail(GetForgetpasswordDetails request){

        Optional<Users> userEmail = userRepository.findByEmailAndIsActiveTrue(request.getEmail());

        if (userEmail.isEmpty()) {
            throw new UserNotFoundException("User is Not Found!");
        }

        String otp =  String.valueOf(new Random().nextInt(9000) + 1000);
        Users user = userEmail.get();

        ForgetPassword forgetpassword = new ForgetPassword();
        forgetpassword.setUserId(user.getId());
        forgetpassword.setOtp(otp);
        forgetpassword.setCreatedAt(LocalDateTime.now());
        forgetpassword.setExpirationTime(LocalDateTime.now().plusMinutes(2));
        forgetpassword.setVerified(false);
        forgetpassword.setUsed(false);
        forgetPasswordRepository.save(forgetpassword);   

        mailUtils.sendOtpEmail(request.getEmail(), otp);

        return true;    
    }

}
