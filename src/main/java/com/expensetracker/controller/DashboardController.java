package com.expensetracker.controller;

import com.expensetracker.entity.User;
import com.expensetracker.service.ExpenseService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private ExpenseService expenseService;

    @GetMapping("/summary")
    @ResponseBody
    public Object dashboard(HttpSession session) {

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "Please login first";
        }

        Map<String, Object> dashboard = new HashMap<>();

        dashboard.put("totalExpenses",
                expenseService.getTotalExpenses(loggedInUser));

        dashboard.put("totalAmount",
                expenseService.getTotalAmount(loggedInUser));

        dashboard.put("todayExpense",
                expenseService.getTodayExpense(loggedInUser));

        dashboard.put("monthlyExpense",
                expenseService.getMonthlyExpense(loggedInUser));

        dashboard.put("highestExpense",
                expenseService.getHighestExpense(loggedInUser));

        dashboard.put("lowestExpense",
                expenseService.getLowestExpense(loggedInUser));

        dashboard.put("averageExpense",
                expenseService.getAverageExpense(loggedInUser));

        return dashboard;
    }}
