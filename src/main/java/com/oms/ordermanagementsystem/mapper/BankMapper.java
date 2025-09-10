package com.oms.ordermanagementsystem.mapper;

import com.oms.ordermanagementsystem.dto.AccountDto;
import com.oms.ordermanagementsystem.dto.CustomerDto;
import com.oms.ordermanagementsystem.dto.TransactionDto;
import com.oms.ordermanagementsystem.entity.Account;
import com.oms.ordermanagementsystem.entity.Customer;
import com.oms.ordermanagementsystem.entity.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BankMapper {
    CustomerDto toDto(Customer customer);
    AccountDto toDto(Account account);
    TransactionDto toDto(Transaction transaction);

    Customer toEntity(CustomerDto dto);
    Account toEntity(AccountDto dto);
    Transaction toEntity(TransactionDto dto);
}

