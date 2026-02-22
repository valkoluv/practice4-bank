package com.valkoluv.practice4.bank.domain.model;

import com.valkoluv.practice4.bank.domain.events.DomainEvent;
import com.valkoluv.practice4.bank.domain.events.MoneyDepositedEvent;
import com.valkoluv.practice4.bank.domain.events.MoneyWithdrawnEvent;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String id;
    private double balance;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    public Account(String id, double initialBalance) {
        this.id = id;
        this.balance = initialBalance;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Недостатньо коштів або невірна сума!");
        }
        this.balance -= amount;
        domainEvents.add(new MoneyWithdrawnEvent(id, amount));
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума має бути більшою за 0!");
        }
        this.balance += amount;
        domainEvents.add(new MoneyDepositedEvent(id, amount));
    }

    public List<DomainEvent> getDomainEvents() {
        return new ArrayList<>(domainEvents);
    }

    public void clearEvents() {
        domainEvents.clear();
    }

    public String getId() { return id; }
    public double getBalance() { return balance; }
}