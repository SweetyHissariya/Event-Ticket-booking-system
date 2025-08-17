package com.example.ticketbooking.service;


import com.example.ticketbooking.dto.PaymentEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentEventProducer {

    public static final String TOPIC ="payment-initiated-topic";

    @Autowired
    private KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public void paymentInitiatedEvent(int fare){
        PaymentEvent event = new PaymentEvent(fare, "INITIATED");
        kafkaTemplate.send(TOPIC, event);
    }

}
