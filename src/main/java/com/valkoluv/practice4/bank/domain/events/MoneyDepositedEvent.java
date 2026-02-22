package com.valkoluv.practice4.bank.domain.events;

import java.time.LocalDateTime;

public record MoneyDepositedEvent(String accountId, double amount, LocalDateTime occurredOn) implements DomainEvent {
    public MoneyDepositedEvent(String accountId, double amount) {
        this(accountId, amount, LocalDateTime.now());
    }
}