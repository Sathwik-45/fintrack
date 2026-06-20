package com.fintrack.fintrack_backend.service;

import com.fintrack.fintrack_backend.entity.Expense;
import com.fintrack.fintrack_backend.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ExpenseService {
    @Autowired
    private ExpenseRepository expenseRepository;
    public Expense addExpense(Expense expense)
    {
        return expenseRepository.save(expense);
    }
    public List <Expense> getAllExpenses(Long userId)
    {
        return expenseRepository.findByUserId(userId);
    }
    public void deleteExpense(Long id)
    {
        expenseRepository.deleteById(id);
    }

}
