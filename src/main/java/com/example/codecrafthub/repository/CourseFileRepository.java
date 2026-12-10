package com.example.codecrafthub.repository;

import com.example.codecrafthub.model.Course;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Repository
public class CourseFileRepository {
    private final ObjectMapper objectMapper;
    private final Path filePath = Path.of("data", "courses.json");

    public CourseFileRepository(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.objectMapper.findAndRegisterModules();
    }

    public synchronized List<Course> findAll() {
        try {
            ensureFileExists();
            return objectMapper.readValue(
                    filePath.toFile(),
                    new TypeReference<List<Course>>() {
                    }
            );
        } catch (IOException exception) {
            throw new RuntimeException("Could not read courses file", exception);
        }
    }

    public synchronized void saveAll(List<Course> courses) {
        try {
            ensureFileExists();
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(filePath.toFile(), courses);
        } catch (IOException exception) {
            throw new RuntimeException("Could not save courses file", exception);
        }
    }

    private void ensureFileExists() throws IOException {
        Files.createDirectories(filePath.getParent());
        if (Files.notExists(filePath)) {
            Files.writeString(filePath, "[]");
        }
    }
}
