package com.expensetracker.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.Dto.GetLogoutDetails;
import com.expensetracker.Entity.AccessTokens;
import com.expensetracker.Entity.RefreshTokens;
import com.expensetracker.Exceptions.TokenNotFoundException;
import com.expensetracker.Repository.AccessTokensRepository;
import com.expensetracker.Repository.RefreshTokensRepository;
import com.expensetracker.Utils.ValidationUtil;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/user")
public class LogoutController {

    @Autowired
    private AccessTokensRepository accessTokensRepository;

    @Autowired
    private RefreshTokensRepository refreshTokensRepository;

    @PutMapping("/logout")
    @Transactional
    public ResponseEntity<Boolean> userLogout(@Valid @RequestBody GetLogoutDetails request) {

        ValidationUtil.validateFields(request.getAccessToken(), "Access Token");   
        ValidationUtil.validateFields(request.getRefreshToken(), "Refresh Token");   

        String accessToken = request.getAccessToken();
        String refreshToken = request.getRefreshToken();

        Optional<AccessTokens> access = accessTokensRepository.findByAccessTokenAndIsActiveTrue(accessToken);

        if (access.isEmpty()) {
            throw new TokenNotFoundException("Aceess Token is Not Found!");
        }

        AccessTokens accessTokens =  access.get();

        if (!accessTokens.isActive()) {
            throw new RuntimeException("AccessToken is already inactive!");
        }

        Optional<RefreshTokens> refresh = refreshTokensRepository.findByRefreshTokenAndIsActiveTrue(refreshToken);

        if (refresh.isEmpty()) {
            throw new TokenNotFoundException("RefreshToken is not present!");
        }

        RefreshTokens refreshTokens = refresh.get();


        if (!refreshTokens.isActive()) {
            throw new RuntimeException("RefreshToken is already inactive!");
        }

        accessTokens.setActive(false);
        refreshTokens.setActive(false);

        accessTokensRepository.save(accessTokens);
        refreshTokensRepository.save(refreshTokens);

        return ResponseEntity.ok(true);
    }

}
