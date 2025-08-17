package com.example.eventservice.dao;

import com.example.eventservice.entity.Event;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EventRepository extends MongoRepository<Event, String> {
    public Event findByEventName(String eventName);
}
