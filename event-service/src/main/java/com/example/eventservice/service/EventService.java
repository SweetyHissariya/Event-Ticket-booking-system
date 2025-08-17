package com.example.eventservice.service;


import com.example.eventservice.dao.EventRepository;
import com.example.eventservice.entity.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventService {
     private  static final Logger logger=LoggerFactory.getLogger(EventService.class);

    @Autowired
    private EventRepository eventRepository;
    public Event createEvent( Event e){
        logger.info("creating events", e.getEventName());
        return eventRepository.save(e);
    }
    public Event getEventByName(String eventName){
        return eventRepository.findByEventName(eventName);
    }
}
