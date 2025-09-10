package com.oms.ordermanagementsystem.service;

import com.oms.ordermanagementsystem.dto.TransactionDto;
import com.oms.ordermanagementsystem.mapper.TransactionMapper;
import com.oms.ordermanagementsystem.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository repository;
    private final TransactionMapper mapper;

    public List<TransactionDto> getByAccount(Long accountId) {
        return repository.findByAccountId(accountId)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public List<TransactionDto> getByDateRange(Long accountId, LocalDate start, LocalDate end) {
        return repository.findByAccountIdAndDateBetween(
                        accountId,
                        start.atStartOfDay(),
                        end.atTime(23, 59)
                ).stream()
                .map(mapper::toDto)
                .toList();
    }
}

