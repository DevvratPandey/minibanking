package com.devvrat.minibanking.controller;

import com.devvrat.minibanking.dto.CreateAccountRequest;
import com.devvrat.minibanking.model.Account;
import com.devvrat.minibanking.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    // constructor injection: write it yourself, same as OrderService
    AccountController(AccountService accountService){
        this.accountService = accountService;   // store what was passed in
    }
    @PostMapping
    public Account create(@Valid @RequestBody CreateAccountRequest request) {
        return accountService.create(request);
    }

    @GetMapping("/{id}")
    public Account getById(@PathVariable Long id) {
        return accountService.getById(id);
    }
}
