package com.oms.ordermanagementsystem.service;

import com.oms.ordermanagementsystem.dto.AccountDto;
import com.oms.ordermanagementsystem.entity.Account;
import com.oms.ordermanagementsystem.entity.Customer;
import com.oms.ordermanagementsystem.mapper.AccountMapper;
import com.oms.ordermanagementsystem.repository.AccountRepository;
import com.oms.ordermanagementsystem.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository repository;
    private final CustomerRepository customerRepository;
    private final AccountMapper mapper;

    public AccountDto create(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Account account = new Account();
        account.setCustomer(customer);
        account.setBalance(BigDecimal.ZERO);
        return mapper.toDto(repository.save(account));
    }

    public AccountDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public AccountDto deposit(Long accountId, BigDecimal amount) {
        Account account = repository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setBalance(account.getBalance().add(amount));
        return mapper.toDto(repository.save(account));
    }

    public AccountDto withdraw(Long accountId, BigDecimal amount) {
        Account account = repository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }
        account.setBalance(account.getBalance().subtract(amount));
        return mapper.toDto(repository.save(account));
    }
}

