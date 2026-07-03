package com.expensetracker.controller;

import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import com.expensetracker.service.ExpenseService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.expensetracker.dto.ExpenseResponseDTO;
import java.util.stream.Collectors;

import com.expensetracker.dto.ExpenseResponseDTO;
import java.util.stream.Collectors;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // ==========================
    // Add Expense
    // ==========================
    @PostMapping("/add")
    @ResponseBody
    public String addExpense(
            @Valid @ModelAttribute Expense expense,
            BindingResult result,
            HttpSession session) {

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "Please login first";
        }

        if (result.hasErrors()) {

            StringBuilder errors = new StringBuilder();

            result.getFieldErrors().forEach(error ->
                    errors.append(error.getField())
                            .append(" : ")
                            .append(error.getDefaultMessage())
                            .append("\n"));

            return errors.toString();
        }

        expense.setUser(loggedInUser);

        expenseService.addExpense(expense);

        return "Expense Added Successfully";
    }

    // ==========================
    // Get All Expenses
    // ==========================
    @GetMapping("/all")
    @ResponseBody
    public List<ExpenseResponseDTO> getAllExpenses(HttpSession session) {

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return List.of();
        }

        List<Expense> expenses = expenseService.getExpensesByUser(loggedInUser);

        return expenses.stream().map(expense -> {

            ExpenseResponseDTO dto = new ExpenseResponseDTO();

            dto.setId(expense.getId());
            dto.setTitle(expense.getTitle());
            dto.setDescription(expense.getDescription());
            dto.setAmount(expense.getAmount());
            dto.setCategory(expense.getCategory());
            dto.setPaymentMode(expense.getPaymentMode());
            dto.setExpenseDate(expense.getExpenseDate().toString());
            dto.setUserName(expense.getUser().getName());

            return dto;

        }).collect(Collectors.toList());
    }

    // ==========================
    // Get Expense By ID
    // ==========================
    @GetMapping("/{id}")
    @ResponseBody
    public Expense getExpense(@PathVariable("id") Long id) {

        return expenseService.getExpenseById(id);

    }

    // ==========================
    // Update Expense
    // ==========================
    @GetMapping("/update")
    @ResponseBody
    public String updateExpense(

            @RequestParam("id") Long id,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("amount") Double amount,
            @RequestParam("category") String category,
            @RequestParam("paymentMode") String paymentMode,
            @RequestParam("expenseDate") String expenseDate) {

        Expense expense = expenseService.getExpenseById(id);

        if (expense == null) {
            return "Expense Not Found";
        }

        expense.setTitle(title);
        expense.setDescription(description);
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setPaymentMode(paymentMode);
        expense.setExpenseDate(LocalDate.parse(expenseDate));

        expenseService.updateExpense(expense);

        return "Expense Updated Successfully";
    }

    // ==========================
    // Delete Expense
    // ==========================
    @GetMapping("/delete")
    @ResponseBody
    public String deleteExpense(@RequestParam("id") Long id) {

        expenseService.deleteExpense(id);

        return "Expense Deleted Successfully";
    }

    @GetMapping("/category/{category}")
    @ResponseBody
    public List<Expense> getExpensesByCategory(
            @PathVariable("category") String category,
            HttpSession session) {

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return List.of();
        }

        return expenseService.getExpensesByCategory(loggedInUser, category);
    }

    @GetMapping("/date")
    @ResponseBody
    public List<Expense> getExpensesByDateRange(

            @RequestParam("start") String start,

            @RequestParam("end") String end,

            HttpSession session) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return List.of();
        }

        return expenseService.getExpensesByDateRange(
                loggedInUser,
                LocalDate.parse(start),
                LocalDate.parse(end));
    }

    @GetMapping("/title/{title}")
    @ResponseBody
    public List<Expense> getExpensesByTitle(

            @PathVariable(value = "title") String title,

            HttpSession session) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return List.of();
        }

        return expenseService.getExpensesByTitle(loggedInUser, title);
    }

    @GetMapping("/payment/{paymentMode}")
    @ResponseBody
    public List<Expense> getExpensesByPaymentMode(

            @PathVariable("paymentMode") String paymentMode,

            HttpSession session) {

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return List.of();
        }

        return expenseService.getExpensesByPaymentMode(
                loggedInUser,
                paymentMode);
    }

    @GetMapping("/amount")
    @ResponseBody
    public List<Expense> getExpensesByAmountRange(

            @RequestParam("min") Double min,

            @RequestParam("max") Double max,

            HttpSession session) {

        User loggedInUser =
                (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return List.of();
        }

        return expenseService.getExpensesByAmountRange(
                loggedInUser,
                min,
                max);
    }
}