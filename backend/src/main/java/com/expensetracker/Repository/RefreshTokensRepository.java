package com.expensetracker.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.expensetracker.Entity.RefreshTokens;

@Repository
public interface RefreshTokensRepository extends JpaRepository<RefreshTokens, Long> {
    
    Optional<RefreshTokens> findByRefreshTokenAndIsActiveTrue(String refreshToken);
    Optional<RefreshTokens> findByUserIdAndIsActiveTrue(Long userId);
}
