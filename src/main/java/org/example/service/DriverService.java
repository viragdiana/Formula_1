package org.example.service;

import org.example.model.Driver;
import org.example.repository.Repository;

import java.util.List;

public class DriverService {
    private final Repository<Driver> driverRepository;

    public DriverService(Repository<Driver> driverRepository) {
        this.driverRepository = driverRepository;
    }

    public List<Driver> getAll() {
        return driverRepository.findAll();
    }

    // TODO TASK 2: filter method here

    // TODO TASK 3: sort method here

    // TODO TASK 6: ranking method here
}
