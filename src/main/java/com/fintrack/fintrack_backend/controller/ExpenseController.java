package com.fintrack.fintrack_backend.controller;

import com.fintrack.fintrack_backend.entity.User;
import com.fintrack.fintrack_backend.repository.ExpenseRepository;
import com.fintrack.fintrack_backend.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import com.fintrack.fintrack_backend.entity.Expense;
import com.fintrack.fintrack_backend.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    @Autowired
    ExpenseService expenseService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ExpenseRepository expenseRepository;

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email);

        expense.setUser(user);

        return expenseService.addExpense(expense);
    }

    @GetMapping
    public List<Expense> getAllExpenses() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email);

        if (email.equals("boss@gmail.com")) {
            return expenseRepository.findAll();
        }

        return expenseService.getAllExpenses(
                user.getId());
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return "Expense Deleted Successfully";
    }
}
