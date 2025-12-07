package com.sneha.straight_line.services;

import com.sneha.straight_line.DTOs.TaskRequest;
import com.sneha.straight_line.entities.Category;
import com.sneha.straight_line.entities.Expense;
import com.sneha.straight_line.entities.Task;
import com.sneha.straight_line.repositories.ExpenseRepository;
import com.sneha.straight_line.repositories.TaskRepository;
import com.sneha.straight_line.responses.ExpenseResponse;
import com.sneha.straight_line.responses.TaskResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private final TaskRepository taskRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    private ExpenseService expenseService;

    public TaskService(TaskRepository taskRepository, ExpenseService expenseService) {
        this.taskRepository = taskRepository;
        this.expenseService = expenseService;
    }

    public void calculateTaskDetails(Task t){
        t.setEndDate(t.getStartDate().plusDays(t.getPeriod()));
        t.setDaysLeft(Math.toIntExact(ChronoUnit.DAYS.between(LocalDate.now(), t.getEndDate())));
        double amountPerHour = t.getLimitAmount()/(t.getPeriod()*24);
        long hoursOver = ChronoUnit.HOURS.between(t.getStartDate(), LocalDateTime.now());
        t.setAvailableAmount(amountPerHour* hoursOver);
    }

    public void createTask(TaskRequest taskRequest){

        Task task= new Task();

        task.setTaskName(taskRequest.getTaskName());
        task.setLimitAmount(taskRequest.getLimitAmount());
        task.setPeriod(taskRequest.getPeriod());
        if(taskRequest.getStartDate()==null){
            task.setStartDate(LocalDateTime.now());
        }
        else{
            task.setStartDate(taskRequest.getStartDate());
        }
        task.setEndDate(taskRequest.getStartDate().plusDays(taskRequest.getPeriod()));
        task.setDaysLeft(Math.toIntExact(ChronoUnit.DAYS.between(LocalDate.now(), task.getEndDate())));
        System.out.println("Days Left: "+task.getDaysLeft());
        System.out.println("Hours left: "+task.getDaysLeft()*24);
        double amountPerHour = taskRequest.getLimitAmount()/(task.getPeriod()*24);
        System.out.println("Amount per hour" +amountPerHour);
        //LocalDate currentDate= LocalDate.now();
        long hoursOver = ChronoUnit.HOURS.between(task.getStartDate(), LocalDateTime.now());
        System.out.println("Hours over: "+ hoursOver);
        task.setAvailableAmount(amountPerHour* hoursOver);
        taskRepository.save(task);
    }

    public TaskResponse getTaskById(Integer taskId){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new RuntimeException("Task not found"));
        TaskResponse singleTask= new TaskResponse();

        singleTask.setTaskName(task.getTaskName());
        singleTask.setPeriod(task.getPeriod());
        singleTask.setAvailableAmount(task.getAvailableAmount());
        singleTask.setLimitAmount(task.getLimitAmount());
        singleTask.setTotalAmountSpent(task.getTotalAmountSpent());
        singleTask.setStartDate(LocalDate.from(task.getStartDate()));
        singleTask.setEndDate(LocalDate.from(task.getEndDate()));
        singleTask.setDaysLeft(task.getDaysLeft());
        expenseService.getExpensesOfTask(taskId);

        return singleTask;
    }

    public List<TaskResponse> getAllTasks(){
        List<TaskResponse> allTaskResponse= new ArrayList<>();
        List<Task> tasks= taskRepository.findAll();

        for(Task task: tasks){
            TaskResponse singleResponse= new TaskResponse();
            singleResponse.setTaskName(task.getTaskName());
            singleResponse.setPeriod(task.getPeriod());
            singleResponse.setAvailableAmount(task.getAvailableAmount());
            singleResponse.setLimitAmount(task.getLimitAmount());
            singleResponse.setTotalAmountSpent(task.getTotalAmountSpent());
            singleResponse.setStartDate(LocalDate.from(task.getStartDate()));
            singleResponse.setEndDate(LocalDate.from(task.getEndDate()));
            singleResponse.setDaysLeft(task.getDaysLeft());
            allTaskResponse.add(singleResponse);
        }
        return allTaskResponse;
    }

    public void updateTask(Integer taskId, TaskRequest request){
        Task t = taskRepository.findById(taskId)
                .orElseThrow(()-> new RuntimeException("Task not Found"));

       // System.out.println(t.getTaskName());
        if(request.getTaskName()!=null) t.setTaskName(request.getTaskName());
        //System.out.println(t.getTaskName());
        if((request.getLimitAmount()) != 0) t.setLimitAmount(request.getLimitAmount()); // double cannot be null the null check will always fail
        if(request.getPeriod()!=null) t.setPeriod(request.getPeriod());
        if(request.getStartDate()!=null) t.setStartDate(request.getStartDate());
        calculateTaskDetails(t);

        taskRepository.save(t);
    }

    public void deleteTask( Integer taskId){
        if(taskId == null){
            throw new IllegalArgumentException("Task Id cannot be null");
        }
        Task t = taskRepository.findById(taskId).orElseThrow(()-> new RuntimeException("Task not found"));
        List<Expense> expenses= expenseRepository.findByTask_id(taskId);
        if(expenses!=null){
            for( Expense e: expenses) {expenseService.deleteExpense(e.getId());}
        }
        taskRepository.delete(t);
    }

    public HashMap<String,Double> expenseStatistics(Integer taskId){
        Task t = taskRepository.findById(taskId).orElseThrow(()-> new RuntimeException("Task not found"));
        List<ExpenseResponse> expenses= expenseService.getExpensesOfTask(taskId);
        HashMap<String, Double> statistics = new HashMap<>();
        double sumOfAmountSpent=0.0;
        for(ExpenseResponse expenseResponse: expenses){
            sumOfAmountSpent = sumOfAmountSpent+ expenseResponse.getSpentAmount();
            statistics.compute(
                    expenseResponse.getCategoryName(),
                    (k,v)-> (v == null)
                            ? expenseResponse.getSpentAmount()
                            : v + expenseResponse.getSpentAmount());

        }
        double finalSumOfAmountSpent = sumOfAmountSpent;
        statistics.replaceAll((k, v)->(v/ finalSumOfAmountSpent)*100);

        return statistics;

    }

}
