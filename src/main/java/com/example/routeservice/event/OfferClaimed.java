package com.example.routeservice.event;

import java.time.Instant;
import java.util.UUID;

public record OfferClaimed(
        UUID eventId,
        Long offerId,
        String volunteer,
        Instant goodUntil
) {
}
