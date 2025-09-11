package com.expensetracker.Entity;

import java.math.BigDecimal;
import java.sql.Date;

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
@Table(name = "recurringTransactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecurringTransactions {
    

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "userId", nullable = false)
    private Long userId;

    @Column(name = "categoryId", nullable = false)
    private Long categoryId;

    @Column(name = "accountId", nullable = false)
    private Long accountId;

    @Column(name = "type", nullable = false, length = 20)
    private String type;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "frequency")
    private String frequency;

    @Column(name = "nextDueDate")
    private Date nextDueDate; 


}
