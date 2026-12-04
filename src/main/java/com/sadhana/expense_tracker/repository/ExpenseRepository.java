package com.sadhana.expense_tracker.repository;
import java.time.LocalDate;
import java.util.List;


import com.sadhana.expense_tracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByCategoryIgnoreCase(String category);

List<Expense> findByDateBetween(LocalDate start, LocalDate end);
}