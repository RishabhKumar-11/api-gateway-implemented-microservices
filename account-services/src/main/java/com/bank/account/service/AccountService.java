package com.bank.account.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.account.entity.Account;
import com.bank.account.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;

    public Account save(Account a) {
        return repository.save(a);
    }

    public List<Account> getByCustomerId(int customerId) {
        return repository.findByCustomerId(customerId);
    }
}
