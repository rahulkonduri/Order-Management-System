package com.oms.ordermanagementsystem.mapper;

import com.oms.ordermanagementsystem.dto.AccountDto;
import com.oms.ordermanagementsystem.entity.Account;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    AccountDto toDto(Account account);

    Account toEntity(AccountDto dto);
}
