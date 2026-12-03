package com.example.demo.DAO;

import com.example.demo.Model.BankAccountEntity;
import com.example.demo.Repository.BankAccountRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class BankAccountDAO {
    private final BankAccountRepository repository;

    public BankAccountDAO(BankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccountEntity save(BankAccountEntity account) {
        return repository.save(account);
    }

    public List<BankAccountEntity> findAll() {
        return repository.findAll();
    }

    public Optional<BankAccountEntity> findById(int id) {
        return repository.findById(id);
    }

    public Optional<BankAccountEntity> findByAccountNumber(String accountNumber) {
        return repository.findByAccountNumber(accountNumber);
    }

    public List<BankAccountEntity> findByAccountType(String accountType) {
        return repository.findByAccountTypeIgnoreCase(accountType);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }
}
