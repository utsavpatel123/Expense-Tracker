package com.expensetracker.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.expensetracker.Entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users ,Long>{

    Boolean existsByEmailAndIsActiveTrue(String email);
    boolean existsByPhoneAndIsActiveTrue(String phone);

    Optional<Users> findByEmailAndIsActiveTrue(String email);
    Optional<Users> findByIdAndIsActiveTrue(Long userId);

}
