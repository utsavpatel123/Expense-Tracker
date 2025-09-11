package com.expensetracker.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.expensetracker.Entity.Transactions;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions, Long> {
    
    List<Transactions> findAllByUserIdAndIsActiveTrue(Long userId);
    Optional<Transactions> findByIdAndUserIdAndIsActiveTrue(Long id, Long userId);

}
