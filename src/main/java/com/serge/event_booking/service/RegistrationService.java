package com.serge.event_booking.service;

import com.serge.event_booking.dto.RegistrationRequest;
import com.serge.event_booking.dto.RegistrationView;
import com.serge.event_booking.model.Event;
import com.serge.event_booking.model.Registration;
import com.serge.event_booking.model.Student;
import com.serge.event_booking.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private EventService eventService;

    @Autowired
    private StudentService studentService;

    public List<RegistrationView> getAllRegistrations() {
        return registrationRepository.findAll()
                .stream()
                .map(this::toView)
                .collect(Collectors.toList());
    }

    public List<RegistrationView> getRegistrationsByStudentNumber(String studentNumber) {
        return studentService.getStudentByStudentId(studentNumber)
                .map(student -> registrationRepository.findByStudentId(student.getId())
                        .stream()
                        .map(this::toView)
                        .collect(Collectors.toList()))
                .orElseGet(List::of);
    }

    public RegistrationView createRegistration(RegistrationRequest request) {
        Event event = eventService.getEventOrThrow(request.getEventId());
        if (event.getAvailableSeats() == null || event.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats for this event");
        }

        Student student = studentService.findOrCreateStudent(request.getStudentNumber(), request.getStudentName());

        Optional<Registration> existingRegistration = registrationRepository
                .findByStudentIdAndEventId(student.getId(), request.getEventId());

        if (existingRegistration.isPresent()) {
            throw new RuntimeException("Student is already registered for this event");
        }

        Event updatedEvent = eventService.decrementAvailableSeats(request.getEventId());

        Registration registration = new Registration(student.getId(), request.getEventId());
        return toView(registrationRepository.save(registration), student, updatedEvent);
    }

    private RegistrationView toView(Registration registration) {
        Student student = studentService.getStudentById(registration.getStudentId())
                .orElse(new Student(registration.getStudentId(), "Unknown student", ""));
        Event event = eventService.getEventOrThrow(registration.getEventId());
        return toView(registration, student, event);
    }

    private RegistrationView toView(Registration registration, Student student, Event event) {
        RegistrationView view = new RegistrationView();
        view.setId(registration.getId());
        view.setStudentId(student.getId());
        view.setStudentName(student.getName());
        view.setStudentNumber(student.getStudentId());
        view.setEventId(event.getId());
        view.setEventTitle(event.getTitle());
        view.setEventLocation(event.getLocation());
        view.setEventDate(event.getDate());
        view.setRegistrationDate(registration.getRegistrationDate());
        return view;
    }
}
