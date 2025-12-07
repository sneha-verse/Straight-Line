package com.sneha.straight_line.DTOs;


import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TaskRequest {

    private String taskName;
    private double limitAmount;
    private Integer period;
    private LocalDateTime startDate;
}
