package com.example.eventservice.service;

import com.example.eventservice.dao.EventRepository;
import com.example.eventservice.entity.Event;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TicketBookedConsumer {

    @Autowired
    private EventRepository eventRepository;

    @KafkaListener(topics = "ticket-booked-topic", groupId = "event-service-group")
    public void consume(ConsumerRecord<String, String> record){
        String message = record.value();
        String[] parts = message.split(":");
        String eventName = parts[0];
        int seatsBooked = Integer.parseInt(parts[1]);
        Event event = eventRepository.findByEventName(eventName);
        if (event != null) {
            event.setTotalSeats(event.getTotalSeats() - seatsBooked);
            eventRepository.save(event);
            System.out.println("Updated seats for event: " + eventName);
        }


    }

}
