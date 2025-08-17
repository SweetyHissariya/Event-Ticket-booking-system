package com.example.eventservice.controller;


import com.example.eventservice.entity.Event;
import com.example.eventservice.service.EventService;
import com.example.eventservice.utility.JwtUtil;
import jakarta.validation.Valid;
import jakarta.ws.rs.Path;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<Event> createEvent(@Valid @RequestBody Event e, @RequestHeader("Authorization") String authHeader){
        String token = authHeader.substring(7);
        String username = jwtUtil.extractSubject(token);
        Event event=eventService.createEvent(e);
        return ResponseEntity.ok(event);
    }

    @GetMapping("/{eventName}")
    public ResponseEntity<Event> getEventByName(@PathVariable String eventName){
        Event e=eventService.getEventByName(eventName);
        return ResponseEntity.ok(e);
    }
}
