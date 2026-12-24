package com.expense.expense_tracker.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id ;
        private String title ;
        private BigDecimal amount ;
        private String type ;
        private String category ;
        private LocalDate transactionDate ;
        private String description ;

        public Long getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public String getType() {
            return type;
        }

        public String getCategory() {
            return category;
        }

        public LocalDate getTransactionDate() {
            return transactionDate;
        }

        public String getDescription() {
            return description;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }

        public void setType(String type) {
            this.type = type;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public void setTransactionDate(LocalDate transactionDate) {
            this.transactionDate = transactionDate;
        }

        public void setDescription(String description) {
            this.description = description;
        }
}
