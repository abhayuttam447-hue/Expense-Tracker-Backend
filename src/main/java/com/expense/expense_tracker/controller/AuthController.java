package com.expense.expense_tracker.controller;

import com.expense.expense_tracker.dto.AuthResponse;
import com.expense.expense_tracker.dto.LoginRequest;
import com.expense.expense_tracker.dto.RegisterRequest;
import com.expense.expense_tracker.entity.AppUser;
import com.expense.expense_tracker.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService ;

    public AuthController(AuthService authService){

        this.authService = authService ;
    }

    @PostMapping("/register")
    public AppUser register(@RequestBody RegisterRequest request) {

        return authService.register(request);
    }


    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

}
