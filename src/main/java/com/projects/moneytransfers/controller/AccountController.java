package com.projects.moneytransfers.controller;

import com.projects.moneytransfers.entity.Account;
import com.projects.moneytransfers.service.AccountService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<Account> getAll() {
        return accountService.getAllAccounts();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Account create(@Valid @RequestBody CreateAccountRequest request) {
        return accountService.createAccount(
                request.accountNumber(),
                request.ownerName(),
                request.currency(),
                request.initialBalance()
        );
    }

    public record CreateAccountRequest(
            @NotBlank String accountNumber,
            @NotBlank String ownerName,
            @NotBlank String currency,
            @NotNull @PositiveOrZero BigDecimal initialBalance
    ) {
    }
}