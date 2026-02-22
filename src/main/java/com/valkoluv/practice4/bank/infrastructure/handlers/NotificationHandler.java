package com.valkoluv.practice4.bank.infrastructure.handlers;

import com.valkoluv.practice4.bank.domain.events.DomainEvent;

public class NotificationHandler {
    public void handle(DomainEvent event) {
        System.out.println("[SMS] Сповіщення: операція по рахунку пройшла успішно. Подія: " + event.getClass().getSimpleName());
    }
}
