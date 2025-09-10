package com.oms.ordermanagementsystem.service;

import com.oms.ordermanagementsystem.dto.AccountDto;
import com.oms.ordermanagementsystem.dto.CustomerDto;
import com.oms.ordermanagementsystem.dto.TransactionDto;
import com.oms.ordermanagementsystem.entity.Account;
import com.oms.ordermanagementsystem.entity.Customer;
import com.oms.ordermanagementsystem.entity.Transaction;
import com.oms.ordermanagementsystem.exceptions.InsufficientFundsException;
import com.oms.ordermanagementsystem.exceptions.ResourceNotFoundException;
import com.oms.ordermanagementsystem.mapper.BankMapper;
import com.oms.ordermanagementsystem.repository.AccountRepository;
import com.oms.ordermanagementsystem.repository.CustomerRepository;
import com.oms.ordermanagementsystem.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BankService {
    private final CustomerRepository customerRepo;
    private final AccountRepository accountRepo;
    private final TransactionRepository transactionRepo;
    private final BankMapper mapper;

    public BankService(CustomerRepository customerRepo, AccountRepository accountRepo,
                       TransactionRepository transactionRepo, BankMapper mapper) {
        this.customerRepo = customerRepo;
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;
        this.mapper = mapper;
    }

    public CustomerDto createCustomer(CustomerDto dto) {
        Customer saved = customerRepo.save(mapper.toEntity(dto));
        return mapper.toDto(saved);
    }

    public AccountDto createAccount(Long customerId) {
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with the give ID"));

        Account account = new Account();
        account.setCustomer(customer);
        Account saved = accountRepo.save(account);

        return mapper.toDto(saved);
    }

    @Transactional
    public void transfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        Account from = accountRepo.findById(fromAccountId)
                .orElseThrow(() -> new ResourceNotFoundException("From account not found with ID "+fromAccountId));
        Account to = accountRepo.findById(toAccountId)
                .orElseThrow(() -> new ResourceNotFoundException("To account not found with ID "+toAccountId));

        if (from.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds in account "+fromAccountId);
        }

        // debit
        from.setBalance(from.getBalance().subtract(amount));
        Transaction debit = new Transaction();
        debit.setAccount(from);
        debit.setAmount(amount.negate());
        debit.setTransactionType("DEBIT");

        // credit
        to.setBalance(to.getBalance().add(amount));
        Transaction credit = new Transaction();
        credit.setAccount(to);
        credit.setAmount(amount);
        credit.setTransactionType("CREDIT");

        transactionRepo.save(debit);
        transactionRepo.save(credit);

        accountRepo.save(from);
        accountRepo.save(to);
    }

    public List<TransactionDto> getTransactions(Long accountId) {
        return transactionRepo.findByAccountId(accountId).stream()
                .map(mapper::toDto)
                .toList();
    }
}
