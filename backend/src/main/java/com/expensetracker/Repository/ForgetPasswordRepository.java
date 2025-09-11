package com.expensetracker.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.expensetracker.Entity.ForgetPassword;

@Repository
public interface ForgetPasswordRepository extends JpaRepository<ForgetPassword, Long> {
    Optional<ForgetPassword> findTopByUserIdOrderByIdDesc(Long userId);
}
