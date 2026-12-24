package com.expense.expense_tracker.service;

import com.expense.expense_tracker.entity.AppUser;
import com.expense.expense_tracker.repository.AppUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

    @Service
    public class CustomUserDetailsService implements UserDetailsService {

        private final AppUserRepository appUserRepository;

        public CustomUserDetailsService(AppUserRepository appUserRepository) {
            this.appUserRepository = appUserRepository;
        }

        @Override
        public UserDetails loadUserByUsername(String email)
                throws UsernameNotFoundException {

            AppUser appUser = appUserRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new UsernameNotFoundException(
                                    "User not found with email: " + email
                            )
                    );

            return org.springframework.security.core.userdetails.User
                    .withUsername(appUser.getEmail())
                    .password(appUser.getPassword())
                    .roles(appUser.getRole())
                    .build();
        }
    }

