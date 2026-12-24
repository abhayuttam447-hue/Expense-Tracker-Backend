package com.expense.expense_tracker.repository;

import com.expense.expense_tracker.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Calculate total income
    @Query("""
            SELECT COALESCE(SUM(t.amount),0)
            FROM Transaction t
            WHERE UPPER(t.type) = 'INCOME'
                        """)
    BigDecimal getTotalIncome();

    // Calculate total expense
    @Query("""
            SELECT COALESCE(SUM(t.amount),0)
            FROM Transaction t
            WHERE UPPER(t.type) = 'EXPENSE'
            """)
    BigDecimal getTotalExpenses();

    // Filter by transaction type
    List<Transaction> findByTypeIgnoreCase(String type);

    //Filter by category
    List<Transaction>findByCategoryIgnoreCase(String category);

    //Filter transaction between two dates
    List<Transaction> findByTransactionDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    //Filter by  category  and type
    List<Transaction>findByCategoryIgnoreCaseAndTypeIgnoreCase(
            String category,
            String type
    );



}
