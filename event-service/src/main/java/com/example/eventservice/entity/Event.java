package com.example.eventservice.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Document
public class Event {
      @Id
      private String id;
     @NotBlank(message = "Event Name id required")
    private String eventName;
     @NotBlank(message = "Venue is required")
    private String venue;
     @JsonFormat(pattern = "dd-MM-yyyy")
   private LocalDate  eventDate;
     private int totalSeats;
}
