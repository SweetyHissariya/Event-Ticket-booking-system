package com.example.ticketbooking.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventDTO {

    private String id;
    private String eventName;
    private String venue;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate eventDate;
    private int totalSeats;
}
