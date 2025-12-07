package com.sneha.straight_line.entities;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String taskName;
    private double limitAmount;
    private Integer period;
    private LocalDateTime startDate; // local date gives time in year-month-day
    private LocalDateTime endDate;
    private Integer daysLeft;

    private double availableAmount;
    private double totalAmountSpent;

    @OneToMany (mappedBy="task")
    private List<Expense> expenseList;
}
