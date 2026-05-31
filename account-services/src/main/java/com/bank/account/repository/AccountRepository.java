package com.bank.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.account.entity.Account;
import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Integer> {

    List<Account> findByCustomerId(int customerId);
}