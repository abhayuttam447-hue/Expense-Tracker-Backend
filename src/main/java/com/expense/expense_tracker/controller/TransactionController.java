package com.expense.expense_tracker.controller;

import com.expense.expense_tracker.dto.SummaryDTO;
import com.expense.expense_tracker.entity.Transaction;
import com.expense.expense_tracker.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:5173")
public class TransactionController {

    //Dependency injection
    private final TransactionService transactionService;

    //Constructor injection
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // Add transaction
    @PostMapping
    public Transaction addTransaction(@RequestBody Transaction transaction) {
        return transactionService.addTransaction(transaction);
    }

    // Get all transactions
    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    // Get transaction by ID
    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        return transactionService.getTransactionById(id);
    }

    // Update transaction
    @PutMapping("/{id}")
    public Transaction updateTransaction(@PathVariable Long id, @RequestBody Transaction transaction) {
        return transactionService.updateTransaction(id, transaction);
    }

    //Delete transaction
    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return "Transaction deleted successfully";
    }

    // Use of the DTO
    // Get  financial summary
    @GetMapping("/summary")
    public SummaryDTO getSummary() {
        return transactionService.getSummary();
    }


    // Get transaction by type
    @GetMapping("/type/{type}")
    public List<Transaction> getByType(@PathVariable String type) {
        return transactionService.getTransactionsByType(type);
    }

    // Get transaction by category
    @GetMapping("/category/{category}")
    public List<Transaction> getByCategory(@PathVariable String category) {
        return transactionService.getTransactionsByCategory(category);
    }

    //Get transactions between dates
    @GetMapping("/date-range")
    public List<Transaction> getByDateRange(@RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        return transactionService.getTransactionsByDateRange(startDate, endDate);
    }

    // Get transaction by category and type
    @GetMapping("/filter")
    public List<Transaction> filterTransactions(@RequestParam String category, @RequestBody String type){
        return transactionService.getTransactionsByCategoryAndType(category, type);
    }

}
