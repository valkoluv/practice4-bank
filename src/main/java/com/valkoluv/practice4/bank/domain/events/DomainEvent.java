package com.valkoluv.practice4.bank.domain.events;

import java.time.LocalDateTime;

public interface DomainEvent {
    LocalDateTime occurredOn();
}
