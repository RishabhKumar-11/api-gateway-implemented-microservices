package com.bank.customer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bank.customer.entity.Customer;
import com.bank.customer.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    public Customer save(Customer c) {
        return repository.save(c);
    }

    public List<Customer> getAll() {
        return repository.findAll();
    }

    public Customer getById(int id) {
        return repository.findById(id).orElse(null);
    }

    // ✅ ✅ MICRO SERVICE CALL USING EUREKA
    public List<?> getAccounts(int customerId) {

        // ✅ USE SERVICE NAME (NOT localhost)
        String url = "http://account-service/accounts/customer/" + customerId;

        return restTemplate.getForObject(url, List.class);
    }
}