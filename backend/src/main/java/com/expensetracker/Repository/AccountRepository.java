package com.expensetracker.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.expensetracker.Entity.Accounts;

@Repository
public interface AccountRepository extends JpaRepository<Accounts, Long> {
    List<Accounts> findAllByUserIdAndIsActiveTrue(Long userId);
    Optional<Accounts> findByIdAndUserIdAndIsActiveTrue(Long id, Long userId);
}
