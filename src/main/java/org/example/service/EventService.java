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
    public List<Event> getFirst(int count) {
        return eventRepository.findAll().stream()
                .limit(count)
                .toList();
    }

    public int computePoints(Event event) {
        return switch (event.getTyp()) {
            case OVERTAKE -> event.getBasePoints() + 1;
            case FASTEST_LAP -> event.getBasePoints() + 2 * (event.getLap()%3);
            case TRACK_LIMITS -> event.getBasePoints() - 5;
            case COLLISION -> event.getBasePoints() - 10 -  event.getLap();
            case PIT_STOP -> event.getLap() <= 10 ? event.getBasePoints() + 2 : event.getBasePoints();
        };
    }
    // TODO TASK 7: report method here
}
