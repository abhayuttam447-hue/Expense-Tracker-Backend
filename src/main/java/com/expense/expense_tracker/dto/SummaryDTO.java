package com.expense.expense_tracker.dto;

import java.math.BigDecimal;

public record SummaryDTO(BigDecimal totalIncome, BigDecimal totalExpense, BigDecimal balance) {

}
