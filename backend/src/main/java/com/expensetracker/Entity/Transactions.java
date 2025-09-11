package com.expensetracker.Entity;

import java.math.BigDecimal;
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
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transactions {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "userId", nullable = false)
    private Long userId;

    @Column(name = "accountId", nullable = false)
    private Long accountId;

    @Column(name = "categoryId", nullable = false)
    private Long categoryId;
    
    @Column(name = "type", nullable = false, length = 20)
    private String type;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;
    
    // it's optional
    @Column(name = "note", nullable = true)
    private String note;

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "isActive", nullable = false)
    private Boolean isActive = true;

    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;

}
