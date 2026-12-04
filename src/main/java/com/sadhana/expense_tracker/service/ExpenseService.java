package com.sadhana.expense_tracker.service;
import java.time.YearMonth;
import com.sadhana.expense_tracker.model.Expense;
import com.sadhana.expense_tracker.repository.ExpenseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ExpenseService {

    public List<Expense> getByCategory(String category) {
    return repository.findByCategoryIgnoreCase(category);
}

public double getMonthlyTotal(int year, int month) {
    YearMonth ym = YearMonth.of(year, month);
    return repository.findByDateBetween(ym.atDay(1), ym.atEndOfMonth())
            .stream()
            .mapToDouble(Expense::getAmount)
            .sum();
}
    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public List<Expense> getAll() {
        return repository.findAll();
    }

    public Expense add(Expense expense) {
        return repository.save(expense);
    }

    public Expense update(Long id, Expense updated) {
        Expense existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Expense not found: " + id));

        existing.setTitle(updated.getTitle());
        existing.setAmount(updated.getAmount());
        existing.setCategory(updated.getCategory());
        existing.setDate(updated.getDate());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}