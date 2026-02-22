package com.valkoluv.practice4.bank.infrastructure.handlers;

import com.valkoluv.practice4.bank.domain.events.DomainEvent;
import com.valkoluv.practice4.bank.domain.events.MoneyDepositedEvent;
import com.valkoluv.practice4.bank.domain.events.MoneyWithdrawnEvent;

public class TransactionLogger {
    public void handle(DomainEvent event) {
        if (event instanceof MoneyWithdrawnEvent e) {
            System.out.println("[LOG] 🔴 Зняття: Рахунок " + e.accountId() + " | Сума: " + e.amount());
        } else if (event instanceof MoneyDepositedEvent e) {
            System.out.println("[LOG] 🟢 Зарахування: Рахунок " + e.accountId() + " | Сума: " + e.amount());
        }
    }
}
