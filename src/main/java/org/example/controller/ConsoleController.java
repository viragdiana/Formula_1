package org.example.controller;

import org.example.model.Penalty;
import org.example.repository.Repository;
import org.example.repository.TextFileWriter;
import org.example.service.DriverService;
import org.example.service.EventService;
import org.example.model.Driver;
import java.util.List;
import java.util.Scanner;
import org.example.model.Event;
import java.util.Map;

public class ConsoleController {
    private static final String SORTED_FILE = "entities_sorted.txt";
    private static final String REPORT_FILE = "report.txt";
    private static final int FIRST_EVENTS = 5;
    private static final int TOP_COUNT = 5;

    private final DriverService driverService;
    private final EventService eventService;
    private final Repository<Penalty> penaltyRepository;
    private final TextFileWriter fileWriter;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleController(DriverService driverService, EventService eventService,
                             Repository<Penalty> penaltyRepository, TextFileWriter fileWriter) {
        this.driverService = driverService;
        this.eventService = eventService;
        this.penaltyRepository = penaltyRepository;
        this.fileWriter = fileWriter;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            switch (scanner.nextLine().trim()) {
                case "1" -> showAll();
                case "2" -> showFiltered();
                case "3" -> showSorted();
                case "4" -> saveSorted();
                case "5" -> showComputedPoints();
                case "6" -> showRanking();
                case "7" -> saveReport();
                case "0" -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Show all entities");
        System.out.println("2. Filter by team");
        System.out.println("3. Show sorted entities");
        System.out.println("4. Save sorted list to file");
        System.out.println("5. Show computed basePoints");
        System.out.println("6. Show ranking");
        System.out.println("7. Save report");
        System.out.println("0. Exit");
        System.out.print("Option: ");
    }

    // TODO TASK 1: change the texts and Driver.toString(), then compare the output with the PDF
    private void showAll() {
        System.out.println("Drivers loaded: " + driverService.getAll().size());
        System.out.println("Events loaded: " + eventService.getAll().size());
        System.out.println("Penalties loaded: " + penaltyRepository.findAll().size());
        driverService.getAll().forEach(System.out::println);
    }
    // TODO >>> STOP! COMMIT TASK 1 NOW <<<  git add . && git commit -m "Task 1: read JSON and print data" && git push

    // TODO TASK 2: filter by keyboard input
    // Task 2
    private void showFiltered() {
        System.out.print("Input team: ");
        String team = scanner.nextLine().trim();
        driverService.filterActiveByTeam(team).forEach(System.out::println);
    }

    // TODO >>> STOP! COMMIT TASK 2 NOW <<<  git add . && git commit -m "Task 2: filter" && git push

    // TODO TASK 3: sort by two criteria

    // Task 3
    private void showSorted() {
        driverService.getSorted().forEach(System.out::println);
    }
    // TODO >>> STOP! COMMIT TASK 3 NOW <<<  git add . && git commit -m "Task 3: sort" && git push

    // TODO TASK 4: write the sorted list to a file

    // Task 4
    private void saveSorted() {
        List<String> lines = driverService.getSorted().stream()
                .map(Driver::toString)
                .toList();
        fileWriter.write(SORTED_FILE, lines);
    }
    // TODO >>> STOP! COMMIT TASK 4 NOW <<<  git add . && git commit -m "Task 4: save sorted list" && git push

    // TODO TASK 5: calculate basePoints, print the first 5

    // Task 5
    private void showComputedPoints() {
        for (Event event : eventService.getFirst(FIRST_EVENTS)) {
            System.out.printf("Event %d -> raw=%d -> computed=%d%n",
                    event.getId(), event.getBasePoints(), eventService.computePoints(event));
        }
    }
    // TODO >>> STOP! COMMIT TASK 5 NOW <<<  git add . && git commit -m "Task 5: compute basePoints" && git push

    // TODO TASK 6: top 5 ranking
    // Task 6
    private void showRanking() {
        List<Map.Entry<Driver, Integer>> top =
                driverService.getTop(TOP_COUNT, eventService, penaltyRepository.findAll());
        System.out.println("Top " + TOP_COUNT + " Drivers:");
        for (int i = 0; i < top.size(); i++) {
            Driver driver = top.get(i).getKey();
            System.out.printf("%d. %s (%s) -> %d%n",
                    i + 1, driver.getName(), driver.getTeam(), top.get(i).getValue());
        }
        if (!top.isEmpty()) {
            System.out.println("Winning team: " + top.get(0).getKey().getTeam());
        }
    }
    // TODO >>> STOP! COMMIT TASK 6 NOW <<<  git add . && git commit -m "Task 6: ranking" && git push

    // TODO TASK 7: write the report file
    // Task 7
    private void saveReport() {
        fileWriter.write(REPORT_FILE, eventService.createReport());
    }
    // TODO >>> STOP! COMMIT TASK 7 NOW <<<  git add . && git commit -m "Task 7: report" && git push
}
