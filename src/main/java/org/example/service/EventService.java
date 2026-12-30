package org.example.service;

import org.example.model.Event;
import org.example.repository.Repository;

import java.util.List;

public class EventService {
    private final Repository<Event> eventRepository;

    public EventService(Repository<Event> eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAll() {
        return eventRepository.findAll();
    }

    // TODO TASK 5: computePoints and getFirst here

    // TODO TASK 7: report method here
}
