package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.TicketBooking;
import com.example.ticketbooking.service.TicketBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/ticket-booking")
public class TicketBookingController {

    @Autowired
    private TicketBookingService ticketBookingService;

    @PostMapping
    public ResponseEntity<Object> createTicket(@RequestBody TicketBooking ticket) {
        TicketBooking savedTicket = ticketBookingService.createTicket(ticket);

        // Check if this is a fallback ticket
        if (savedTicket.getId() != null && savedTicket.getId() < 0) {
            return ResponseEntity.status(503).body("Event service is down, please try later");
        }

        return ResponseEntity.ok(savedTicket);
    }
}
