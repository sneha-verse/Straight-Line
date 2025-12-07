package com.sneha.straight_line.responses;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskResponse {
    private String taskName;
    private double limitAmount;
    private Integer period;
    private LocalDate startDate;
    private Integer daysLeft;
    private LocalDate endDate;
    private double availableAmount;
    private double totalAmountSpent;

}
