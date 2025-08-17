package com.example.ticketbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TicketEventProducer {
    private static final String TOPIC = "ticket-booked-topic";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendTicketBookedEvent(String eventName, int seatsBooked) {
        String message = eventName + ":" + seatsBooked;
        kafkaTemplate.send(TOPIC, message);
    }
}
