package com.serge.event_booking.controller;

import com.serge.event_booking.dto.RegistrationRequest;
import com.serge.event_booking.dto.RegistrationView;
import com.serge.event_booking.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/registration")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @GetMapping
    public ResponseEntity<List<RegistrationView>> getAllRegistrations() {
        return ResponseEntity.ok(registrationService.getAllRegistrations());
    }

    @GetMapping("/student/{studentNumber}")
    public ResponseEntity<List<RegistrationView>> getRegistrationsByStudentNumber(
            @PathVariable String studentNumber) {
        return ResponseEntity.ok(registrationService.getRegistrationsByStudentNumber(studentNumber));
    }

    @PostMapping
    public ResponseEntity<?> createRegistration(@RequestBody RegistrationRequest request) {
        try {
            RegistrationView createdRegistration = registrationService.createRegistration(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdRegistration);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
