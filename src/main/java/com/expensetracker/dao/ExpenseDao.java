package com.expensetracker.dao;

import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import java.time.LocalDate;

import java.util.List;

public interface ExpenseDao {

    void save(Expense expense);

    List<Expense> findAll();

    Expense findById(Long id);

    void update(Expense expense);

    void delete(Expense expense);

    List<Expense> findByUser(User user);

    long getTotalExpenses(User user);

    Double getTotalAmount(User user);

    Double getTodayExpense(User user);

    Double getMonthlyExpense(User user);

    Double getHighestExpense(User user);

    Double getLowestExpense(User user);

    Double getAverageExpense(User user);

    List<Expense> findByCategory(User user, String category);

    List<Expense> findByDateRange(User user, LocalDate start, LocalDate end);

    List<Expense> findByTitle(User user, String title);

    List<Expense> findByPaymentMode(User user, String paymentMode);

    List<Expense> findByAmountRange(User user,
                                    Double min,
                                    Double max);
}