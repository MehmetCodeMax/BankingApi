package com.projects.moneytransfers.repository;

import com.projects.moneytransfers.entity.MoneyTransfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MoneyTransferRepository extends JpaRepository<MoneyTransfer, Long> {
}
