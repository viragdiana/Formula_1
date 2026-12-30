package org.example.service;

import org.example.model.Entity;
import org.example.repository.Repository;

import java.util.List;

public class EntityService {
    private final Repository<Entity> entityRepository;

    public EntityService(Repository<Entity> entityRepository) {
        this.entityRepository = entityRepository;
    }

    public List<Entity> getAll() {
        return entityRepository.findAll();
    }

    // TODO TASK 2: filter method here

    // TODO TASK 3: sort method here

    // TODO TASK 6: ranking method here
}
