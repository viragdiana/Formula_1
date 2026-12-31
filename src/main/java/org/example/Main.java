package org.example;

import org.example.controller.ConsoleController;
import org.example.model.Driver;
import org.example.model.Event;
import org.example.model.Penalty;
import org.example.repository.JsonRepository;
import org.example.repository.Repository;
import org.example.repository.TextFileWriter;
import org.example.service.DriverService;
import org.example.service.EventService;

public class Main {
    public static void main(String[] args) {
        Repository<Driver> driverRepository = new JsonRepository<>("drivers.json", Driver.class);
        Repository<Event> eventRepository = new JsonRepository<>("events.json", Event.class);
        Repository<Penalty> penaltyRepository = new JsonRepository<>("penalties.json", Penalty.class);

        DriverService driverService = new DriverService(driverRepository);
        EventService eventService = new EventService(eventRepository);

        new ConsoleController(driverService, eventService,
                penaltyRepository, new TextFileWriter()).run();
    }
}
