package com.sneha.straight_line.controllers;


import com.sneha.straight_line.DTOs.TaskRequest;
import com.sneha.straight_line.entities.Task;
import com.sneha.straight_line.responses.TaskResponse;
import com.sneha.straight_line.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/task")
    public String createTask(@RequestBody TaskRequest taskRequest){
        taskService.createTask(taskRequest);
        return ("Task Created Successfully");
    }

    @GetMapping("/all_tasks/{taskId}")
    public TaskResponse getTask(@PathVariable Integer taskId){
        return taskService.getTaskById(taskId);
    }

    @GetMapping("/all_tasks")
    public List<TaskResponse> getAllTasks(){
        return taskService.getAllTasks();
    }

    @PutMapping("/task/{taskId}")
    public String updateTask(@PathVariable Integer taskId, @RequestBody TaskRequest taskRequest){
        taskService.updateTask(taskId, taskRequest);
        return (" Task "+taskId+" has been updated succesfully");
    }

    @DeleteMapping("/task/{taskId}")
    public String deleteTask(@PathVariable Integer taskId){
        taskService.deleteTask(taskId);
        return ("Task deleted successfully");
    }

    @GetMapping("task/{taskId}/statistics")
    public Map<String, Double> getStatsOfTask(@PathVariable Integer taskId){
        return taskService.expenseStatistics(taskId);
    }

}
