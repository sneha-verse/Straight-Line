package com.sneha.straight_line.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "my_seq", sequenceName="my_seq", allocationSize = 1)
    // this allocation size=1 will make sure sequence is 1,2,3 otherwise it will skip numbers and keep 1,51,101
    //Hibernate will reserve IDs in blocks of the allocation size, if we dont give it will be default 50. So, if the application restarts before using all allocated IDs in the block, the remaining numbers are lost therefore gaps appear.
    //So defining allocationSize=1 ensures, One call per insert, no skipped numbers.
    private Integer id;
    private String expenseName;
    private double spentAmount;
    private LocalDate transactionDate;

    @ManyToOne
    @JoinColumn(name="task_id")
    private Task task;

    @ManyToOne
    @JoinColumn(name="category_name")
    private Category category;

}
