package com.valkoluv.practice4.bank.application;

import com.valkoluv.practice4.bank.domain.events.DomainEvent;
import com.valkoluv.practice4.bank.domain.model.Account;
import com.valkoluv.practice4.bank.infrastructure.handlers.NotificationHandler;
import com.valkoluv.practice4.bank.infrastructure.handlers.TransactionLogger;

public class TransferService {
    private final TransactionLogger logger;
    private final NotificationHandler notifier;

    public TransferService(TransactionLogger logger, NotificationHandler notifier) {
        this.logger = logger;
        this.notifier = notifier;
    }

    public void transfer(Account fromAccount, Account toAccount, double amount) {
        fromAccount.withdraw(amount);
        toAccount.deposit(amount);

        publishEvents(fromAccount);
        publishEvents(toAccount);
    }

    private void publishEvents(Account account) {
        for (DomainEvent event : account.getDomainEvents()) {
            logger.handle(event);
            notifier.handle(event);
        }
        account.clearEvents();
    }
}
