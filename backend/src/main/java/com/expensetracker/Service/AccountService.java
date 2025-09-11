package com.expensetracker.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.expensetracker.Dto.GetAccountDetails;
import com.expensetracker.Entity.Accounts;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.AccountRepository;
import com.expensetracker.Utils.ValidationUtil;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    // Add Account Details
    public Boolean addAccountDetails(GetAccountDetails request, Long userId) {

        ValidationUtil.validateFields(request.getName(), "Account Name");
        ValidationUtil.validateFields(request.getType(), "Account Type");
        ValidationUtil.validateFields(request.getBalance(), "Account Balance");

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Accounts accounts = new Accounts();
        accounts.setName(request.getName());
        accounts.setType(request.getType());
        accounts.setBalance(request.getBalance());
        accounts.setUserId(userId);
        accounts.setCreatedAt(LocalDateTime.now());
        accountRepository.save(accounts);

        return true;

    }

    // Get Account Details
    public List<Accounts> getAccountDetails(Long userId) {

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        return accountRepository.findAllByUserIdAndIsActiveTrue(userId);
    }

    // Update Account Details
    public Boolean updateAccountDetails(GetAccountDetails request, Long userId) {

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Optional<Accounts> existingAccounts = accountRepository.findByIdAndUserIdAndIsActiveTrue(request.getId(),
                userId);

        if (existingAccounts.isPresent()) {

            ValidationUtil.validateFields(request.getName(), "Account Name");
            ValidationUtil.validateFields(request.getType(), "Account Type");

            Accounts accounts = existingAccounts.get();
            accounts.setName(request.getName());
            accounts.setType(request.getType());
            accountRepository.save(accounts);
            return true;
            
        }

        return false;
    }

    // Delete Account Details
    public Boolean deleteAccountDetails(Long id, Long userId){

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Optional<Accounts> existingAccount = accountRepository.findByIdAndUserIdAndIsActiveTrue(id, userId);    

        if (existingAccount.isPresent()) {
            
           Accounts accounts = existingAccount.get();
           accounts.setIsActive(false);
           accountRepository.save(accounts);
           return true;
        }
    
        return false;
    }

}
