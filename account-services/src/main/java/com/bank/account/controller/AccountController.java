package com.bank.account.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.account.entity.Account;
import com.bank.account.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping
    public Account create(@RequestBody Account a) {
        return service.save(a);
    }

    @GetMapping("/customer/{customerId}")
    public List<Account> getByCustomer(@PathVariable int customerId) {
        return service.getByCustomerId(customerId);
    }
}
