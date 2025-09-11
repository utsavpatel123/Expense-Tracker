package com.expensetracker.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.expensetracker.Entity.AccessTokens;

@Repository
public interface AccessTokensRepository extends JpaRepository<AccessTokens, Long> {
 
    Optional<AccessTokens> findByUserIdAndIsActiveTrue(Long userId);
    Optional<AccessTokens> findByAccessTokenAndIsActiveTrue(String accessToken);
}
