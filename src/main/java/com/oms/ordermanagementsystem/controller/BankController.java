package com.oms.ordermanagementsystem.controller;

import com.oms.ordermanagementsystem.dto.AccountDto;
import com.oms.ordermanagementsystem.dto.CustomerDto;
import com.oms.ordermanagementsystem.dto.TransactionDto;
import com.oms.ordermanagementsystem.service.BankService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BankController {
    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @PostMapping("/customers")
    public CustomerDto createCustomer(@RequestBody CustomerDto dto) {
        return bankService.createCustomer(dto);
    }

    @PostMapping("/accounts/{customerId}")
    public AccountDto createAccount(@PathVariable Long customerId) {
        return bankService.createAccount(customerId);
    }

    @PostMapping("/transactions/transfer")
    public String transfer(@RequestParam Long fromAccountId,
                           @RequestParam Long toAccountId,
                           @RequestParam BigDecimal amount) {
        bankService.transfer(fromAccountId, toAccountId, amount);
        return "Transfer successful";
    }

    @GetMapping("/transactions/{accountId}")
    public List<TransactionDto> getTransactions(@PathVariable Long accountId) {
        return bankService.getTransactions(accountId);
    }
}
