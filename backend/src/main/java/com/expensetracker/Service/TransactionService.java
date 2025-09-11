package com.expensetracker.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.expensetracker.Dto.GetTransactionDetails;
import com.expensetracker.Entity.Accounts;
import com.expensetracker.Entity.Transactions;
import com.expensetracker.Exceptions.InsufficientBalanceException;
import com.expensetracker.Exceptions.InvalidTransactionTypeException;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.AccountRepository;
import com.expensetracker.Repository.TransactionRepository;
import com.expensetracker.Utils.ValidationUtil;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    public Boolean addTransactionDetails(GetTransactionDetails request, Long userId) {

        if (userId == null) {
            throw new UserNotFoundException("User Not Found!");
        }

        // Validate request fields
        ValidationUtil.validateFields(request.getAccountId(), "Account Id");
        ValidationUtil.validateFields(request.getCategoryId(), "Category Id");
        ValidationUtil.validateFields(request.getType(), "Transaction Type");
        ValidationUtil.validateFields(request.getAmount(), "Transaction Amount");

        // Fetch account first
        Accounts account = accountRepository.findByIdAndUserIdAndIsActiveTrue(request.getAccountId(), userId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Check type and update balance safely
        if ("EXPENSE".equalsIgnoreCase(request.getType())) {
            if (account.getBalance().compareTo(request.getAmount()) < 0) {
                throw new InsufficientBalanceException("Insufficient balance for this expense!");
            }
            account.setBalance(account.getBalance().subtract(request.getAmount()));
        } else if ("INCOME".equalsIgnoreCase(request.getType())) {
            account.setBalance(account.getBalance().add(request.getAmount()));
        } else {
            throw new InvalidTransactionTypeException("Transaction type must be INCOME or EXPENSE");
        }

        // Save transaction
        Transactions transactions = new Transactions();
        transactions.setAccountId(request.getAccountId());
        transactions.setCategoryId(request.getCategoryId());
        transactions.setUserId(userId);
        transactions.setAmount(request.getAmount());
        transactions.setType(request.getType());
        transactions.setUpdatedAt(LocalDateTime.now());
        transactions.setDate(LocalDateTime.now());

        if (request.getNote() != null && !request.getNote().isBlank()) {
            transactions.setNote(request.getNote());
        }

        transactionRepository.save(transactions);

        // Save updated account balance
        accountRepository.save(account);

        return true;
    }

    // Get Transactions
    public List<Transactions> getTransactionDetails(Long userId) {

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        return transactionRepository.findAllByUserIdAndIsActiveTrue(userId);
    }

    // Update Transaction
    public Boolean updateTransaction(GetTransactionDetails request, Long userId) {

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Optional<Transactions> existingTransactionOpt = transactionRepository
                .findByIdAndUserIdAndIsActiveTrue(request.getId(), userId);

        if (existingTransactionOpt.isEmpty()) {
            return false;
        }

        Transactions oldTransaction = existingTransactionOpt.get();

        ValidationUtil.validateFields(request.getAccountId(), "Account Id");
        ValidationUtil.validateFields(request.getCategoryId(), "Category Id");
        ValidationUtil.validateFields(request.getType(), "Transaction Type");
        ValidationUtil.validateFields(request.getAmount(), "Transaction Amount");

        // 1) Old Account
        Optional<Accounts> oldAccountOpt = accountRepository
                .findByIdAndUserIdAndIsActiveTrue(oldTransaction.getAccountId(), userId);

        // 2) New Account
        Optional<Accounts> newAccountOpt = accountRepository
                .findByIdAndUserIdAndIsActiveTrue(request.getAccountId(), userId);

        if (oldAccountOpt.isEmpty() || newAccountOpt.isEmpty()) {
            throw new RuntimeException("Account not found!");
        }

        Accounts oldAccount = oldAccountOpt.get();
        Accounts newAccount = newAccountOpt.get();

        // ---------- STEP 1: UNDO old transaction ----------
        if ("EXPENSE".equalsIgnoreCase(oldTransaction.getType())) {
            oldAccount.setBalance(oldAccount.getBalance().add(oldTransaction.getAmount())); // add back
        } else if ("INCOME".equalsIgnoreCase(oldTransaction.getType())) {
            oldAccount.setBalance(oldAccount.getBalance().subtract(oldTransaction.getAmount())); // remove income
        }

        accountRepository.save(oldAccount);

        // ---------- STEP 2: APPLY new transaction ----------
        if ("EXPENSE".equalsIgnoreCase(request.getType())) {
            if (newAccount.getBalance().compareTo(request.getAmount()) < 0) {
                throw new InsufficientBalanceException("Insufficient balance for this expense!");
            }
            newAccount.setBalance(newAccount.getBalance().subtract(request.getAmount())); // subtract new expense
        } else if ("INCOME".equalsIgnoreCase(request.getType())) {
            newAccount.setBalance(newAccount.getBalance().add(request.getAmount())); // add new income
        } else {
            throw new InvalidTransactionTypeException("Transaction type must be INCOME or EXPENSE");
        }

        accountRepository.save(newAccount);

        // ---------- STEP 3: Update transaction record ----------
        oldTransaction.setAccountId(request.getAccountId());
        oldTransaction.setCategoryId(request.getCategoryId());
        oldTransaction.setType(request.getType());
        oldTransaction.setAmount(request.getAmount());
        oldTransaction.setUpdatedAt(LocalDateTime.now());
        transactionRepository.save(oldTransaction);

        return true;
    }

    // Delete Transaction
    public Boolean deleteTransaction(Long id, Long userId) {

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Optional<Transactions> existingTransaction = transactionRepository.findByIdAndUserIdAndIsActiveTrue(id, userId);

        if (existingTransaction.isPresent()) {

            Transactions transactions = existingTransaction.get();

            Optional<Accounts> existingAccounts = accountRepository
                    .findByIdAndUserIdAndIsActiveTrue(transactions.getAccountId(), userId);

            if (existingAccounts.isEmpty()) {
                return false;
            }

            Accounts accounts = existingAccounts.get();

            if ("EXPENSE".equalsIgnoreCase(transactions.getType())) {

                accounts.setBalance(accounts.getBalance().add(transactions.getAmount()));

            } else if ("INCOME".equalsIgnoreCase(transactions.getType())) {

                if (accounts.getBalance().compareTo(transactions.getAmount()) < 0) {

                    throw new InsufficientBalanceException("Insufficient balance for this expense!");
                }

                accounts.setBalance(accounts.getBalance().subtract(transactions.getAmount()));
            } else {
                throw new InvalidTransactionTypeException("Transaction type must be INCOME or EXPENSE");
            }

            transactions.setIsActive(false);
            transactionRepository.save(transactions);
            return true;

        }

        return false;
    }

}
