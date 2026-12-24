package com.expense.expense_tracker.service;

import com.expense.expense_tracker.dto.SummaryDTO;
import com.expense.expense_tracker.entity.Transaction;
import com.expense.expense_tracker.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository){
        this.transactionRepository = transactionRepository;
    }

    //Creation transaction
    public Transaction addTransaction(Transaction transaction){
        return transactionRepository.save(transaction);
    }

    //Get all transactions
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }


    //Get transaction by ID
    public Transaction getTransactionById(Long id){
        return transactionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Transaction not found"));
    }

    //Update transaction
    public Transaction updateTransaction(Long id, Transaction updatedTransaction){
        Transaction existing = getTransactionById(id);

        existing.setTitle(updatedTransaction.getTitle());
        existing.setAmount(updatedTransaction.getAmount());
        existing.setType(updatedTransaction.getType());
        existing.setCategory(updatedTransaction.getCategory());
        existing.setTransactionDate(updatedTransaction.getTransactionDate());
        existing.setDescription(updatedTransaction.getDescription());

        return transactionRepository.save(existing);

    }
    // Delete transaction
    public void deleteTransaction(Long id){
        if(!transactionRepository.existsById(id)){
            throw new RuntimeException("Transaction not found");
        }
        transactionRepository.deleteById(id);

    }

    //  Use the DTO
    // Financial summary
    public SummaryDTO getSummary(){

        BigDecimal income = transactionRepository.getTotalIncome();

        BigDecimal expenses = transactionRepository.getTotalExpenses();

        BigDecimal balance = income.subtract(expenses);

        return new SummaryDTO(income, expenses, balance);
    }

    // Filter by type
    public List<Transaction> getTransactionsByType(String type) {

        return transactionRepository.findByTypeIgnoreCase(type);
    }

    // Filter by category
    public List<Transaction> getTransactionsByCategory(String category){

        return transactionRepository.findByCategoryIgnoreCase(category);
    }

    // Filter by date range
    public List<Transaction> getTransactionsByDateRange(
            LocalDate startDate,
            LocalDate endDate){
        if( startDate == null || endDate == null || startDate.isAfter(endDate)){
            throw new IllegalArgumentException("Invalid date range");
        }

        return transactionRepository.findByTransactionDateBetween(
                startDate, endDate);
    }

    // Filter by category and type
    public List<Transaction> getTransactionsByCategoryAndType(
            String category, String type){
        return transactionRepository.findByCategoryIgnoreCaseAndTypeIgnoreCase(
                category, type);
    }



}
