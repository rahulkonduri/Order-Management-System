package com.oms.ordermanagementsystem.dto;

import java.math.BigDecimal;

public record AccountDto(Long id, Long customerId, BigDecimal balance) {}
