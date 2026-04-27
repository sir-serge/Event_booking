package com.serge.event_booking.config;

import com.serge.event_booking.model.Event;
import com.serge.event_booking.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedEvents(EventRepository eventRepository) {
        return args -> {
            List<Event> events = List.of(
                    new Event(null, "AUCA Tech Talk", "Main Auditorium", LocalDateTime.of(2026, 5, 4, 10, 0), 120),
                    new Event(null, "Campus Sports Day", "Sports Ground", LocalDateTime.of(2026, 5, 7, 14, 0), 80),
                    new Event(null, "Student Leadership Forum", "Conference Hall", LocalDateTime.of(2026, 5, 10, 9, 30), 60),
                    new Event(null, "Career and Internship Fair", "Exhibition Center", LocalDateTime.of(2026, 5, 14, 11, 0), 150),
                    new Event(null, "Duplicate Test Event", "Room B12", LocalDateTime.of(2026, 5, 16, 15, 0), 1),
                    new Event(null, "Sold Out Test Event", "Room C01", LocalDateTime.of(2026, 5, 18, 9, 0), 0),
                    new Event(null, "Almost Full Test Event", "Room D22", LocalDateTime.of(2026, 5, 19, 13, 30), 2)
            );

            for (Event event : events) {
                if (eventRepository.findByTitle(event.getTitle()).isEmpty()) {
                    eventRepository.save(event);
                }
            }
        };
    }
}
