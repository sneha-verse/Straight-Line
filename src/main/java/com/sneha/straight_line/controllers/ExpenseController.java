package com.sneha.straight_line.controllers;

import com.sneha.straight_line.DTOs.ExpenseRequest;
import com.sneha.straight_line.responses.ExpenseResponse;
import com.sneha.straight_line.services.ExpenseService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/expense")
    public String addExpense(@RequestBody ExpenseRequest expenseRequest){
        expenseService.addExpense(expenseRequest);
        return ("Expense added succesfully");
    }

    @GetMapping("/expenses/task/{taskId}")
    public List<ExpenseResponse> getExpensesOfTask(@PathVariable Integer taskId){
        return expenseService.getExpensesOfTask(taskId);
    }

    @PutMapping("/expense/{expenseId}")
    public String updateExpense(@PathVariable Integer expenseId, @RequestBody ExpenseRequest expenseRequest){
        expenseService.updateExpense(expenseId,expenseRequest);
        return (" Expense has been updated successfully");
    }

    @DeleteMapping("/expense/{expenseId}")
    public String deleteExpense(@PathVariable Integer expenseId){
        expenseService.deleteExpense(expenseId);
        return (" Expense deleted successfully");
    }


}
