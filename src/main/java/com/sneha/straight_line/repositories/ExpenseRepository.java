package com.sneha.straight_line.repositories;

import com.sneha.straight_line.entities.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    List<Expense> findByTask_id(Integer taskId);
}
