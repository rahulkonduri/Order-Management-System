package com.oms.ordermanagementsystem.dto;

import java.math.BigDecimal;

public record TransactionDto(Long id, Long accountId, BigDecimal amount, String transactionType) {}

