package com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.application.internal.event;

import com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.domain.model.events.DomainEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class DomainEventPublisherImpl implements DomainEventPublisher {

    private final ApplicationEventPublisher publisher;

    public DomainEventPublisherImpl(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }
    @Override
    public void publish(DomainEvent event) {
        publisher.publishEvent(event);
    }
}