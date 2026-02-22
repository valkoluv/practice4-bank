package com.valkoluv.practice4.bank;

import com.valkoluv.practice4.bank.application.TransferService;
import com.valkoluv.practice4.bank.domain.model.Account;
import com.valkoluv.practice4.bank.infrastructure.handlers.NotificationHandler;
import com.valkoluv.practice4.bank.infrastructure.handlers.TransactionLogger;

public class Main {
    public static void main(String[] args) {
        TransactionLogger logger = new TransactionLogger();
        NotificationHandler notifier = new NotificationHandler();
        TransferService transferService = new TransferService(logger, notifier);

        Account account1 = new Account("UA-001", 5000.0);
        Account account2 = new Account("UA-002", 1000.0);

        System.out.println("=== Баланс ДО переказу ===");
        System.out.println(account1.getId() + ": " + account1.getBalance());
        System.out.println(account2.getId() + ": " + account2.getBalance());
        System.out.println("--------------------------\n");

        transferService.transfer(account1, account2, 1500.0);

        System.out.println("\n=== Баланс ПІСЛЯ переказу ===");
        System.out.println(account1.getId() + ": " + account1.getBalance());
        System.out.println(account2.getId() + ": " + account2.getBalance());
    }
}