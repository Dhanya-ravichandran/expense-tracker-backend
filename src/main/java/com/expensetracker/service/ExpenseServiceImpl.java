package com.expensetracker.service;

import com.expensetracker.dao.ExpenseDao;
import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import com.expensetracker.exception.ExpenseNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    @Autowired
    private ExpenseDao expenseDao;

    @Override
    public void addExpense(Expense expense) {
        expenseDao.save(expense);
    }

    @Override
    public List<Expense> getAllExpenses() {
        return expenseDao.findAll();
    }

    @Override
    public Expense getExpenseById(Long id) {

        Expense expense = expenseDao.findById(id);

        if (expense == null) {
            throw new ExpenseNotFoundException(
                    "Expense not found with ID : " + id);
        }

        return expense;
    }

    @Override
    public void updateExpense(Expense expense) {
        expenseDao.update(expense);
    }

    @Override
    public void deleteExpense(Long id) {

        Expense expense = getExpenseById(id);

        expenseDao.delete(expense);
    }

    @Override
    public List<Expense> getExpensesByUser(User user) {
        return expenseDao.findByUser(user);
    }

    @Override
    public long getTotalExpenses(User user) {
        return expenseDao.getTotalExpenses(user);
    }

    @Override
    public Double getTotalAmount(User user) {
        return expenseDao.getTotalAmount(user);
    }

    @Override
    public Double getTodayExpense(User user) {
        return expenseDao.getTodayExpense(user);
    }

    @Override
    public Double getMonthlyExpense(User user) {
        return expenseDao.getMonthlyExpense(user);
    }

    @Override
    public Double getHighestExpense(User user) {
        return expenseDao.getHighestExpense(user);
    }

    @Override
    public Double getLowestExpense(User user) {
        return expenseDao.getLowestExpense(user);
    }

    @Override
    public Double getAverageExpense(User user) {
        return expenseDao.getAverageExpense(user);
    }

    @Override
    public List<Expense> getExpensesByCategory(User user, String category) {
        return expenseDao.findByCategory(user, category);
    }

    @Override
    public List<Expense> getExpensesByDateRange(User user,
                                                LocalDate start,
                                                LocalDate end) {
        return expenseDao.findByDateRange(user, start, end);
    }

    @Override
    public List<Expense> getExpensesByTitle(User user, String title) {
        return expenseDao.findByTitle(user, title);
    }

    @Override
    public List<Expense> getExpensesByPaymentMode(User user, String paymentMode) {
        return expenseDao.findByPaymentMode(user, paymentMode);
    }

    @Override
    public List<Expense> getExpensesByAmountRange(User user,
                                                  Double min,
                                                  Double max) {
        return expenseDao.findByAmountRange(user, min, max);
    }
}
