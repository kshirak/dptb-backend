package com.example.dptb.Service;

import com.example.dptb.Entity.EventsEntity;
import com.example.dptb.Repository.EventsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventsService {

    @Autowired
    private EventsRepository eventsRepository;

    public List<EventsEntity> getAllEvents() {
        return eventsRepository.findAll();
    }

    public EventsEntity createEvent(EventsEntity event) {
        return eventsRepository.save(event);
    }

    public void deleteEvent(Long id) {
        eventsRepository.deleteById(id);
    }
}