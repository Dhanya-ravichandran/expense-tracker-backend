package com.expensetracker.service;

import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import java.time.LocalDate;

import java.util.List;

public interface ExpenseService {

    void addExpense(Expense expense);

    List<Expense> getAllExpenses();

    Expense getExpenseById(Long id);

    void updateExpense(Expense expense);

    void deleteExpense(Long id);

    List<Expense> getExpensesByUser(User user);

    long getTotalExpenses(User user);

    Double getTotalAmount(User user);

    Double getTodayExpense(User user);

    Double getMonthlyExpense(User user);

    Double getHighestExpense(User user);

    Double getLowestExpense(User user);

    Double getAverageExpense(User user);

    List<Expense> getExpensesByCategory(User user, String category);

    List<Expense> getExpensesByDateRange(User user,
                                         LocalDate start,
                                         LocalDate end);

    List<Expense> getExpensesByTitle(User user, String title);

    List<Expense> getExpensesByPaymentMode(User user, String paymentMode);

    List<Expense> getExpensesByAmountRange(User user,
                                           Double min,
                                           Double max);
}