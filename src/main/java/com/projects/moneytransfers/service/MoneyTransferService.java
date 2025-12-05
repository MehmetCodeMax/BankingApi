package com.projects.moneytransfers.service;

import com.projects.moneytransfers.entity.Account;
import com.projects.moneytransfers.entity.MoneyTransfer;
import com.projects.moneytransfers.entity.MoneyTransferStatus;
import com.projects.moneytransfers.repository.AccountRepository;
import com.projects.moneytransfers.repository.MoneyTransferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class MoneyTransferService {

    private final AccountRepository accountRepository;
    private final MoneyTransferRepository moneyTransferRepository;
    private final TransferStrategy transferStrategy;

    public MoneyTransferService(AccountRepository accountRepository,
                                MoneyTransferRepository moneyTransferRepository,
                                TransferStrategy transferStrategy) {
        this.accountRepository = accountRepository;
        this.moneyTransferRepository = moneyTransferRepository;
        this.transferStrategy = transferStrategy;
    }

    @Transactional
    public MoneyTransfer transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        Account from = accountRepository.findByAccountNumber(fromAccountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Kaynak hesap bulunamadı: " + fromAccountNumber));
        Account to = accountRepository.findByAccountNumber(toAccountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Hedef hesap bulunamadı: " + toAccountNumber));

        MoneyTransfer transfer = new MoneyTransfer();
        transfer.setFromAccount(from);
        transfer.setToAccount(to);
        transfer.setAmount(amount);
        transfer.setStatus(MoneyTransferStatus.PENDING);

        // Önce kaydı PENDING olarak oluştur
        moneyTransferRepository.save(transfer);

        try {
            // Strategy ile iş kurallarını uygula
            transferStrategy.validate(from, to, amount);
            transferStrategy.apply(from, to, amount);

            // Hesap bakiyelerini ve transfer durumunu güncelle
            accountRepository.save(from);
            accountRepository.save(to);

            transfer.setStatus(MoneyTransferStatus.COMPLETED);
            return moneyTransferRepository.save(transfer);
        } catch (RuntimeException ex) {
            transfer.setStatus(MoneyTransferStatus.FAILED);
            transfer.setFailureReason(ex.getMessage());
            moneyTransferRepository.save(transfer);
            throw ex;
        }
    }
}