package com.nym.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDto {
    private Long id;
    private String transactionId;
    private String paymentMethod;
    private Double amount;
    private LocalDateTime paymentTime;
    private String Status;
    }
