package org.example;

import org.example.controller.ConsoleController;
import org.example.model.Entity;
import org.example.model.Event;
import org.example.model.Extra;
import org.example.repository.JsonRepository;
import org.example.repository.Repository;
import org.example.repository.TextFileWriter;
import org.example.service.EntityService;
import org.example.service.EventService;

public class Main {
    public static void main(String[] args) {
        Repository<Entity> entityRepository = new JsonRepository<>("entities.json", Entity.class);
        Repository<Event> eventRepository = new JsonRepository<>("events.json", Event.class);
        Repository<Extra> extraRepository = new JsonRepository<>("extras.json", Extra.class);

        EntityService entityService = new EntityService(entityRepository);
        EventService eventService = new EventService(eventRepository);

        new ConsoleController(entityService, eventService,
                extraRepository, new TextFileWriter()).run();
    }
}
