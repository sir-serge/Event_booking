package com.serge.event_booking.service;

import com.serge.event_booking.model.Event;
import com.serge.event_booking.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event updateEvent(String id, Event eventDetails) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));

        validateEvent(eventDetails);
        event.setTitle(eventDetails.getTitle());
        event.setLocation(eventDetails.getLocation());
        event.setDate(eventDetails.getDate());
        event.setAvailableSeats(eventDetails.getAvailableSeats());

        return eventRepository.save(event);
    }

    public Event getEventOrThrow(String eventId) {
        return eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
    }

    public Event decrementAvailableSeats(String eventId) {
        Event event = getEventOrThrow(eventId);
        if (event.getAvailableSeats() == null || event.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats for this event");
        }

        event.setAvailableSeats(event.getAvailableSeats() - 1);
        return eventRepository.save(event);
    }

    private void validateEvent(Event event) {
        if (event.getTitle() == null || event.getTitle().isBlank()) {
            throw new RuntimeException("Event title is required");
        }
        if (event.getLocation() == null || event.getLocation().isBlank()) {
            throw new RuntimeException("Event location is required");
        }
        if (event.getDate() == null) {
            throw new RuntimeException("Event date is required");
        }
        if (event.getAvailableSeats() == null || event.getAvailableSeats() < 0) {
            throw new RuntimeException("Available seats must be zero or greater");
        }
    }
}
