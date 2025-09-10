package com.oms.ordermanagementsystem.controller;

import com.oms.ordermanagementsystem.dto.TransactionDto;
import com.oms.ordermanagementsystem.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@ControllerAdvice
public class TransactionController {
    private final TransactionService service;

    @GetMapping("/account/{accountId}")
    public List<TransactionDto> getByAccount(@PathVariable Long accountId) {
        return service.getByAccount(accountId);
    }

    @GetMapping("/account/{accountId}/range")
    public List<TransactionDto> getByDateRange(
            @PathVariable Long accountId,
            @RequestParam LocalDate start,
            @RequestParam LocalDate end
    ) {
        return service.getByDateRange(accountId, start, end);
    }
}

