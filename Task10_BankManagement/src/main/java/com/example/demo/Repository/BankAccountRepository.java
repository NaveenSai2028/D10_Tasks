package com.example.demo.Repository;

import com.example.demo.Model.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BankAccountRepository extends JpaRepository<BankAccountEntity, Integer> {
    Optional<BankAccountEntity> findByAccountNumber(String accountNumber);
    List<BankAccountEntity> findByAccountTypeIgnoreCase(String accountType);
}
