package com.projects.moneytransfers.service;

import com.projects.moneytransfers.entity.Account;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DefaultTransferStrategy implements TransferStrategy {

    @Override
    public void validate(Account from, Account to, BigDecimal amount) {
        if (from.getId().equals(to.getId())) {
            throw new IllegalArgumentException("Kaynak ve hedef hesap aynı olamaz");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Tutar pozitif olmalıdır");
        }
        if (!from.getCurrency().equals(to.getCurrency())) {
            throw new IllegalArgumentException("Şu an sadece aynı para biriminde transfer destekleniyor");
        }
        if (from.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Yetersiz bakiye");
        }
    }

    @Override
    public void apply(Account from, Account to, BigDecimal amount) {
        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));
    }
}

