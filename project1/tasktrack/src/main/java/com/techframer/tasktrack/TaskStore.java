package com.techframer.tasktrack;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads and writes the tasks as JSON text in one file.
 */
public class TaskStore {
    private final Path file;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public TaskStore(Path file) {
        this.file = file;
    }

    public List<Task> load() throws IOException {
        if (!Files.exists(file)) {
            return new ArrayList<>();
        }
        String json = Files.readString(file);
        List<Task> tasks = gson.fromJson(json, new TypeToken<List<Task>>() { }.getType());
        return tasks == null ? new ArrayList<>() : tasks;
    }

    public void save(List<Task> tasks) throws IOException {
        Files.writeString(file, gson.toJson(tasks));
    }
}
