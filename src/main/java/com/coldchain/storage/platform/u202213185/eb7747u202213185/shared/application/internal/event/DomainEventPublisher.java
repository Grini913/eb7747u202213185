package com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.application.internal.event;

import com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.domain.model.events.DomainEvent;

public interface DomainEventPublisher {
    void publish(DomainEvent event);

}
