package com.expensetracker.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "forget_password")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ForgetPassword {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "userId", nullable = false)
    private Long userId;

    private String otp;

    private LocalDateTime expirationTime;

    private boolean verified = false;

    private boolean isUsed = false;

    private LocalDateTime createdAt = LocalDateTime.now();

}
