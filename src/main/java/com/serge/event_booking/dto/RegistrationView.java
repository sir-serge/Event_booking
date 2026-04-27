package com.serge.event_booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationView {
    private String id;
    private String studentId;
    private String studentName;
    private String studentNumber;
    private String eventId;
    private String eventTitle;
    private String eventLocation;
    private LocalDateTime eventDate;
    private LocalDateTime registrationDate;
}
