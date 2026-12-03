package com.example.demo.service;

import com.example.demo.DAO.BankAccountDAO;
import com.example.demo.Model.BankAccountEntity;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BankAccountService {
    private final BankAccountDAO dao;

    public BankAccountService(BankAccountDAO dao) {
        this.dao = dao;
    }

    public BankAccountEntity createAccount(BankAccountEntity account) {
        if (dao.findByAccountNumber(account.getAccountNumber()).isPresent()) {
            throw new IllegalArgumentException("Account number already exists: " + account.getAccountNumber());
        }
        if (account.getBalance() == null || account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        if (account.getAccountStatus() == null || account.getAccountStatus().isBlank()) {
            account.setAccountStatus("ACTIVE");
        }
        return dao.save(account);
    }

    public List<BankAccountEntity> getAllAccounts() {
        return dao.findAll();
    }

    public BankAccountEntity getAccountById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Account not found with ID: " + id));
    }

    public BankAccountEntity getByAccountNumber(String accountNumber) {
        return dao.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Account not found with number: " + accountNumber));
    }

    public List<BankAccountEntity> getByAccountType(String accountType) {
        return dao.findByAccountType(accountType);
    }

    public BankAccountEntity updateAccount(int id, BankAccountEntity updated) {
        BankAccountEntity existing = getAccountById(id);
        Optional<BankAccountEntity> accOwner = dao.findByAccountNumber(updated.getAccountNumber());
        if (accOwner.isPresent() && accOwner.get().getId() != id) {
            throw new IllegalArgumentException("Account number already exists: " + updated.getAccountNumber());
        }
        existing.setAccountHolderName(updated.getAccountHolderName());
        existing.setAccountNumber(updated.getAccountNumber());
        existing.setAccountType(updated.getAccountType());
        existing.setBranchName(updated.getBranchName());
        existing.setBalance(updated.getBalance());
        existing.setPhoneNumber(updated.getPhoneNumber());
        existing.setAccountStatus(updated.getAccountStatus());
        return dao.save(existing);
    }

    public void deleteAccount(int id) {
        getAccountById(id);
        dao.deleteById(id);
    }

    public BankAccountEntity deposit(int id, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }
        BankAccountEntity account = getAccountById(id);
        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new IllegalArgumentException("Transactions are not allowed on inactive accounts");
        }
        account.setBalance(account.getBalance().add(amount));
        return dao.save(account);
    }

    public BankAccountEntity withdraw(int id, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }
        BankAccountEntity account = getAccountById(id);
        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new IllegalArgumentException("Transactions are not allowed on inactive accounts");
        }
        if (account.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));
        return dao.save(account);
    }
}
