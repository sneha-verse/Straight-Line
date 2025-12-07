package com.sneha.straight_line.responses;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseResponse {
    private String expenseName;
    private double spentAmount;
    private String categoryName;
    private LocalDate transactionDate;
}
