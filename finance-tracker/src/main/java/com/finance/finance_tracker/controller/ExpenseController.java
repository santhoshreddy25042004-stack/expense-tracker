package com.finance.finance_tracker.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.finance_tracker.entity.Expense;
import com.finance.finance_tracker.repository.ExpenseRepository;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseRepository repository;

    public ExpenseController(ExpenseRepository repository) {
        this.repository = repository;
    }

    // ✅ CREATE - Add new expense
    @PostMapping
    public ResponseEntity<Expense> createExpense(@RequestBody Expense expense) {

        if (expense.getDate() == null) {
            expense.setDate(LocalDate.now());
        }

        Expense saved = repository.save(expense);
        return ResponseEntity.ok(saved);
    }

    // ✅ READ ALL - Get all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // ✅ READ ONE - Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ UPDATE - Update existing expense
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(
            @PathVariable Long id,
            @RequestBody Expense updatedExpense) {

        return repository.findById(id).map(expense -> {

            expense.setTitle(updatedExpense.getTitle());
            expense.setAmount(updatedExpense.getAmount());
            expense.setCategory(updatedExpense.getCategory());
            expense.setType(updatedExpense.getType());
            expense.setDescription(updatedExpense.getDescription());
            expense.setDate(updatedExpense.getDate());

            return ResponseEntity.ok(repository.save(expense));

        }).orElse(ResponseEntity.notFound().build());
    }

    // ✅ DELETE - Delete by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
