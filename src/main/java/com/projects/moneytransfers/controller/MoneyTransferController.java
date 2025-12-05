package com.projects.moneytransfers.controller;

import com.projects.moneytransfers.entity.MoneyTransfer;
import com.projects.moneytransfers.service.MoneyTransferService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transfers")
public class MoneyTransferController {

    private final MoneyTransferService moneyTransferService;

    public MoneyTransferController(MoneyTransferService moneyTransferService) {
        this.moneyTransferService = moneyTransferService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MoneyTransfer createTransfer(@Valid @RequestBody TransferRequest request) {
        return moneyTransferService.transfer(
                request.fromAccountNumber(),
                request.toAccountNumber(),
                request.amount()
        );
    }

    public record TransferRequest(
            @NotBlank String fromAccountNumber,
            @NotBlank String toAccountNumber,
            @NotNull @Positive BigDecimal amount
    ) {
    }
}