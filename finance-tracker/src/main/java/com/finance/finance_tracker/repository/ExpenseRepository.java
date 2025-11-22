package com.finance.finance_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finance.finance_tracker.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}
