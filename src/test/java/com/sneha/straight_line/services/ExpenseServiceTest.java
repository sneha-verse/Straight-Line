package com.sneha.straight_line.services;

import com.sneha.straight_line.DTOs.ExpenseRequest;
import com.sneha.straight_line.entities.Category;
import com.sneha.straight_line.entities.Expense;
import com.sneha.straight_line.entities.Task;
import com.sneha.straight_line.repositories.CategoryRepository;
import com.sneha.straight_line.repositories.ExpenseRepository;
import com.sneha.straight_line.repositories.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

//@SpringBootTest- loads the entire Spring context → heavy, full application
@ExtendWith(MockitoExtension.class)//tells JUnit to use pure Mockito → no Spring context
class ExpenseServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ExpenseService expenseService;

    @Mock
    private CategoryService categoryService;

    @Test
    void testAddExpense_reducesTaskAvailableAmount() {


        Task task = new Task();
        task.setId(1);
        task.setTaskName("Budget");
        task.setLimitAmount(2400);
        task.setPeriod(10);
        task.setStartDate(LocalDateTime.now());
        task.setAvailableAmount(2400 / 240.0);

        when(taskRepository.findById(1)).thenReturn(Optional.of(task));

        ExpenseRequest req = new ExpenseRequest();
        req.setExpenseName("Coffee");
        req.setSpentAmount(10);
        req.setTransactionDate(LocalDate.now());
        req.setTaskId(1);

        Expense savedExpense = new Expense();
        savedExpense.setId(99);
        savedExpense.setExpenseName("Coffee");
        savedExpense.setSpentAmount(10);
        savedExpense.setTask(task);

        when(expenseRepository.save(any(Expense.class))).thenReturn(savedExpense);

        Expense result = expenseService.addExpense(req);

        // validations
        assertNotNull(result);
        assertEquals("Coffee", result.getExpenseName());
        assertEquals(10, result.getSpentAmount());
        assertEquals(1, result.getTask().getId());

        // availableAmount should now be reduced
        double expectedRemaining = (2400 / 240.0) - 10;
        assertEquals(expectedRemaining, task.getAvailableAmount());
    }

    @Test
    void testAddExpense_setsAllDataProperly(){
        Task task = new Task();
        task.setId(2);
        task.setTaskName("House");
        task.setLimitAmount(2400);
        task.setPeriod(10);
        task.setStartDate(LocalDateTime.now());
        task.setAvailableAmount(2400 / 240.0);

        when(taskRepository.findById(2)).thenReturn(Optional.of(task));

        ExpenseRequest req = new ExpenseRequest();
        req.setExpenseName("Electricity");
        req.setSpentAmount(10);
        req.setTransactionDate(LocalDate.now());
        req.setCategoryName("Utilities");
        req.setTaskId(2);

        Category savedCategory = new Category();
        savedCategory.setId(1);
        savedCategory.setName("Utilities");
        when(categoryService.createCategory(anyString())).thenReturn(savedCategory);
        when(categoryRepository.findById(1)).thenReturn(Optional.of(savedCategory));
        when(categoryRepository.save(any(Category.class))).thenReturn(savedCategory);

        Expense savedExpense = new Expense();
        savedExpense.setId(22);
        savedExpense.setExpenseName("Electricity");
        savedExpense.setCategory(savedCategory);
        savedExpense.setSpentAmount(10);
        savedExpense.setTask(task);



        when(expenseRepository.save(any(Expense.class))).thenReturn(savedExpense);

        Expense result = expenseService.addExpense(req);

        // validations
        assertNotNull(result);
        assertEquals("Electricity", result.getExpenseName());
        assertEquals(10, result.getSpentAmount());
        assertEquals(2, result.getTask().getId());
        assertEquals(savedCategory, result.getCategory());

        // availableAmount should now be reduced
        double expectedRemaining = (2400 / 240.0) - 10;
        assertEquals(expectedRemaining, task.getAvailableAmount());

    }
}
