package com.example.ticketbooking.service;


import com.example.ticketbooking.dao.TicketBookingRepository;
import com.example.ticketbooking.dto.EventDTO;
import com.example.ticketbooking.entity.TicketBooking;
import com.example.ticketbooking.exception.EventNotExistException;
import com.example.ticketbooking.exception.SeatsNotAvailableException;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.CompletableFuture;


@Service
public class TicketBookingService{

    @Autowired
    private TicketBookingRepository ticketBookingRepository;
    @Autowired
     private RestTemplate restTemplate;


    @Autowired
    private TicketEventProducer ticketEventProducer;

    @Autowired
    private PaymentEventProducer paymentEventProducer;


    @CircuitBreaker( name="eventServiceCB", fallbackMethod="eventServiceFallback")
    public TicketBooking createTicket(TicketBooking ticket){
            String eventName = ticket.getEventName();
        EventDTO event = null;
            try {
                 event = restTemplate.getForObject(
                        "http://event-service/events/" + eventName,
                        EventDTO.class
                );
                System.out.println("Event received: " + event);
            }
            catch (Exception e){
                e.printStackTrace();
            }

            if (event == null) {
                throw new EventNotExistException("Event with name " + eventName + " does not exist");
            }

            int availableSeats = event.getTotalSeats();
            if (availableSeats < ticket.getNumberOfSeatsBooked()) {
                throw new SeatsNotAvailableException("Not enough seats available");
            }

            TicketBooking savedTicket = ticketBookingRepository.save(ticket);
            ticketEventProducer.sendTicketBookedEvent(eventName, ticket.getNumberOfSeatsBooked());
            paymentEventProducer.paymentInitiatedEvent(ticket.getFare());

            return savedTicket;
        }



    // Must match the return type and params of the main method (+ Throwable)
    public TicketBooking  eventServiceFallback(TicketBooking ticket, Throwable t) {
        System.err.println("Fallback triggered: " + t.getMessage());

        // return a default or dummy ticket
        return new TicketBooking(
                null,                  // id
                ticket.getEventName(), // same event name
                ticket.getNumberOfSeatsBooked(),
                ticket.getFare()
        );
    }

}
