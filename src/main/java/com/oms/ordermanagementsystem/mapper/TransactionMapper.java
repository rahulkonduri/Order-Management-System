package com.oms.ordermanagementsystem.mapper;

import com.oms.ordermanagementsystem.dto.TransactionDto;
import com.oms.ordermanagementsystem.entity.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    TransactionDto toDto(Transaction entity);
    Transaction toEntity(TransactionDto dto);
}

