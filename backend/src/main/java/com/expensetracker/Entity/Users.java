package com.expensetracker.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users", uniqueConstraints = {@UniqueConstraint(columnNames = "email")})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name" , length = 100, nullable = false)
    private String name;

    @Column(name = "email" , length = 100, nullable = false, unique = true)
    private String email;

    @Column(name = "password" , length = 250, nullable = false)
    private String password;

    @Column(name = "countryCode" , nullable = false)
    private String countryCode;

    @Column(name = "phone" , length = 15, nullable = false)
    private String phone;

    @Column(name = "isActive", nullable = false)
    private Boolean isActive = true;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;

}
