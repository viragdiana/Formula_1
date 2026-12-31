package org.example.service;

import org.example.model.Driver;
import org.example.repository.Repository;
import org.example.model.DriverStatus;
import java.util.List;
import java.util.Comparator;
public class DriverService {
    private final Repository<Driver> driverRepository;

    public DriverService(Repository<Driver> driverRepository) {
        this.driverRepository = driverRepository;
    }

    public List<Driver> getAll() {
        return driverRepository.findAll();
    }

    // TODO TASK 2: filter method here
    public List<Driver> filterActiveByTeam(String team) {
        return driverRepository.findAll().stream()
                .filter(driver -> driver.getTeam().equalsIgnoreCase(team))
                .filter(driver -> driver.getStatus() == DriverStatus.ACTIVE)
                .toList();
    }
    // TODO TASK 3: sort method here
    public List<Driver> getSorted() {
        return driverRepository.findAll().stream()
                .sorted(Comparator.comparing(Driver::getSkillLevel, Comparator.reverseOrder())
                        .thenComparing(Driver::getName))
                .toList();
    }
    // TODO TASK 6: ranking method here
}
