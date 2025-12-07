package com.sneha.straight_line.DTOs;


import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseRequest {

    private String expenseName;
    private double spentAmount;
    private LocalDate transactionDate;
    private Integer taskId;
    private String categoryName;
}
