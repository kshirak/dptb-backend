package com.example.dptb.Controller;

import com.example.dptb.Entity.EventsEntity;
import com.example.dptb.Service.EventsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@CrossOrigin(origins = "http://localhost:5173")
public class EventsController {

    @Autowired
    private EventsService eventsService;

    @GetMapping
    public List<EventsEntity> getAllEvents() {
        return eventsService.getAllEvents();
    }

    @PostMapping
    public EventsEntity createEvent(@RequestBody EventsEntity event) {
        return eventsService.createEvent(event);
    }

    @DeleteMapping("/{id}")
    public String deleteEvent(@PathVariable Long id) {
        eventsService.deleteEvent(id);
        return "Event deleted";
    }
}