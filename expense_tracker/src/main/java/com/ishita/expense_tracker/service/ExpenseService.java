package com.ishita.expense_tracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ishita.expense_tracker.model.Expense;
import com.ishita.expense_tracker.repository.ExpenseRepository;

@Service
public class ExpenseService {

@Autowired
private ExpenseRepository expenseRepository;

public Expense saveExpense(Expense expense){
    return expenseRepository.save(expense);

}
public List<Expense> getAllExpenses(){
    return expenseRepository.findAll();
}
public Expense getExpenseById(Long id) {
 return expenseRepository.findById(id).orElse(null);
}
public void deleteExpense(Long id){
    expenseRepository.deleteById(id);
}

public Expense updateExpense(Long id,Expense updatedExpense){

    Expense expense=expenseRepository.findById(id).orElse(null);

    if(expense !=null){
        expense.setTitle(updatedExpense.getTitle());
        expense.setAmount(updatedExpense.getAmount());
        expense.setCategory(updatedExpense.getCategory());
        expense.setDate(updatedExpense.getDate());

        return expenseRepository.save(expense);
        }
        return null;
}
}
