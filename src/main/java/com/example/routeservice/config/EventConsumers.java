package com.example.routeservice.config;

import java.util.function.Consumer;

import com.example.routeservice.event.OfferClaimed;
import com.example.routeservice.repository.ProcessedEvents;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventConsumers {

    private static final Logger log =
            LoggerFactory.getLogger(EventConsumers.class);

    @Bean
    Consumer<OfferClaimed> offerClaimed(ProcessedEvents processed) {
        return event -> {
            if (!processed.firstTime(event.eventId())) {
                log.info("Duplicate event {}: ignored", event.eventId());
                return;
            }

            log.info("Offer {} claimed by {}",
                    event.offerId(), event.volunteer());

            // Sprint 3: create the route here,
            // in the same transaction as the insert
        };
    }
}
