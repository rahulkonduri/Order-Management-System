package com.oms.ordermanagementsystem.dto;

import java.time.LocalDateTime;

public record ErrorResponseDto (
    String message,
    int Status,
    LocalDateTime timeStamp
){}
