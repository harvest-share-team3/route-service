
package com.example.routeservice.repository;

import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class ProcessedEvents {

    private final JdbcClient jdbc;

    public ProcessedEvents(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * Returns true the first time an event ID is seen,
     * false if it has already been processed.
     */
    public boolean firstTime(UUID eventId) {
        return jdbc.sql("""
                INSERT INTO processed_event (event_id)
                VALUES (:id)
                ON CONFLICT DO NOTHING
                """)
                .param("id", eventId)
                .update() == 1;
    }
}
