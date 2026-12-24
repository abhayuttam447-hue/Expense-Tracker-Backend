package com.expense.expense_tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {

    private Long id ;
    private String name ;
    private String email ;
    private String message ;
    private String token ;

}
