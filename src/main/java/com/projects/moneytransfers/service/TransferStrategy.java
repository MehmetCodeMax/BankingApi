package com.projects.moneytransfers.service;

import com.projects.moneytransfers.entity.Account;

import java.math.BigDecimal;

/**
 * Strategy Pattern:
 * Farklı transfer kuralları (aynı banka içi, EFT, döviz vb.) için
 * farklı implementasyonlar yazabilmemizi sağlar.
 */
public interface TransferStrategy {

    void validate(Account from, Account to, BigDecimal amount); // validate ile kontrol ederiz    
    
    void apply(Account from, Account to, BigDecimal amount);// apply ile işlemleri yap
    
}

