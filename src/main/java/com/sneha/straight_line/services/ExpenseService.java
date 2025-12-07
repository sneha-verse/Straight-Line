package com.sneha.straight_line.services;

import com.sneha.straight_line.DTOs.ExpenseRequest;
import com.sneha.straight_line.entities.Category;
import com.sneha.straight_line.entities.Expense;
import com.sneha.straight_line.entities.Task;
import com.sneha.straight_line.exceptions.ExpenseNotFoundException;
import com.sneha.straight_line.repositories.CategoryRepository;
import com.sneha.straight_line.repositories.ExpenseRepository;
import com.sneha.straight_line.repositories.TaskRepository;
import com.sneha.straight_line.responses.ExpenseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private CategoryService categoryService;


    public Expense addExpense(ExpenseRequest expenseRequest){
        Expense expense = new Expense();
        Task task= taskRepository.findById(expenseRequest.getTaskId())
                        .orElseThrow(() -> new RuntimeException("Task not found"));

        expense.setExpenseName(expenseRequest.getExpenseName());
        expense.setSpentAmount(expenseRequest.getSpentAmount());
        //update task when money is spent
        System.out.println("getting available amount"+ task.getAvailableAmount());
        task.setAvailableAmount(task.getAvailableAmount()-expenseRequest.getSpentAmount());
        System.out.println("after deduction:"+ task.getAvailableAmount());
        task.setTotalAmountSpent(task.getTotalAmountSpent()+expenseRequest.getSpentAmount());
        expense.setTask(task);
        Category category= categoryService.createCategory(expenseRequest.getCategoryName());
        expense.setCategory(category);
        if(expenseRequest.getTransactionDate()==null){
            expense.setTransactionDate(LocalDate.now());
        }
        else{
            expense.setTransactionDate(expenseRequest.getTransactionDate());
        }
        //save the updated task
        if (category.getExpenseList()==null) {
            category.setExpenseList(new ArrayList<>());
        }
        category.getExpenseList().add(expense);
        taskRepository.save(task);
        expenseRepository.save(expense);
        return expense;
    }

    public List<ExpenseResponse> getExpensesOfTask(Integer taskId){
        List<ExpenseResponse> responseOfTaskExpenses= new ArrayList<>();
        List<Expense> expenseList= expenseRepository.findByTask_id(taskId);
        for( Expense e : expenseList){
            ExpenseResponse response = new ExpenseResponse();
            response.setExpenseName(e.getExpenseName());
            response.setSpentAmount(e.getSpentAmount());
            response.setCategoryName(e.getCategory().getName());
            response.setTransactionDate(e.getTransactionDate());
            responseOfTaskExpenses.add(response);
        }
        return responseOfTaskExpenses;
    }

    public void updateExpense(Integer expenseId, ExpenseRequest expenseRequest){
        Expense e= expenseRepository.findById(expenseId)
                .orElseThrow(()-> new RuntimeException("Expense not Found"));

        if(expenseRequest.getExpenseName()!=null) e.setExpenseName(expenseRequest.getExpenseName());
        if(expenseRequest.getSpentAmount()!=0) e.setSpentAmount(expenseRequest.getSpentAmount());
        if(expenseRequest.getTransactionDate()!=null) e.setTransactionDate(expenseRequest.getTransactionDate());
        expenseRepository.save(e);
    }

    @Transactional
    public void deleteExpense(Integer expenseId){
        if(expenseId == null){
            throw new IllegalArgumentException("Expense Id cannot be null");
        }
        Expense e=expenseRepository.findById(expenseId)
                .orElseThrow(()-> new ExpenseNotFoundException("Expense with id "+expenseId+ " is not Found"));
        expenseRepository.delete(e);
    }

//    public void deleteExpense(Integer expenseId) {
//        if (expenseId == null) throw new IllegalArgumentException("expenseId must not be null");
//
//        try {
//            expenseRepository.deleteById(expenseId);
//        } catch (EmptyResultDataAccessException ex) {
//            throw new ExpenseNotFoundException("Expense with id " + expenseId + " not found");
//        }
//    }
}
