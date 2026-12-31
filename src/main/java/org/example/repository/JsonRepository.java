package org.example.repository;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

public class JsonRepository<T> implements Repository<T> {
    private final List<T> data;

    public JsonRepository(String fileName, Class<T> typ) {
        this.data = load(fileName, typ);
    }

    @Override
    public List<T> findAll() {
        return data;
    }

    private List<T> load(String fileName, Class<T> typ) {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new IllegalArgumentException("File not found in resources: " + fileName);
            }
            return List.copyOf(mapper.readValue(input,
                    mapper.getTypeFactory().constructCollectionType(List.class, typ)));
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read " + fileName, e);
        }
    }
}
