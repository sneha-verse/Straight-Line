//package com.sneha.straight_line.services;
//
//
//import com.sneha.straight_line.DTOs.TaskRequest;
//import com.sneha.straight_line.entities.Task;
//import com.sneha.straight_line.repositories.TaskRepository;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.time.LocalDateTime;
//
//import static org.mockito.Mockito.when;
//
//@SpringBootTest
//@ExtendWith(MockitoExtension.class)
//public class TaskServiceTest {
//
//    @Mock
//    private TaskRepository taskRepository;
//
//    @InjectMocks
//    private TaskService taskService;
//
//    @Test
//    void testCreateTask_withNoStartDate_setsTodayAndCalculatesEndDate(){
//
//        TaskRequest request = new TaskRequest();
//        request.setTaskName("Test task name");
//        request.setLimitAmount(2400);
//        request.setPeriod(10);
//        request.setStartDate(null);
//
//        LocalDateTime today = LocalDateTime.now();
//
//        Task savedTask = new Task();
//        savedTask.setId(1);
//        savedTask.setTaskName("Test task name");
//        savedTask.setStartDate(today);
//        savedTask.setEndDate(today.plusDays(10));
//        savedTask.setLimitAmount(2400);
//        savedTask.setPeriod(10);
//        savedTask.setAvailableAmount(2400/(10*24.0));
//
//
//
//}
