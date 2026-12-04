package com.sadhana.expense_tracker.controller;

import com.sadhana.expense_tracker.model.Expense;
import com.sadhana.expense_tracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    @GetMapping("/category/{category}")
public List<Expense> getByCategory(@PathVariable String category) {
    return service.getByCategory(category);
}

@GetMapping("/total")
public Map<String, Object> getMonthlyTotal(@RequestParam int year, @RequestParam int month) {
    return Map.of("year", year, "month", month, "total", service.getMonthlyTotal(year, month));
}

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @GetMapping
    public List<Expense> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Expense add(@Valid @RequestBody Expense expense) {
        return service.add(expense);
    }

    @PutMapping("/{id}")
    public Expense update(@PathVariable Long id, @Valid @RequestBody Expense expense) {
        return service.update(id, expense);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
        
    }
}