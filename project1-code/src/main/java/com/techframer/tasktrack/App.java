package com.techframer.tasktrack;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * TaskTrack: a small command-line to-do program.
 */
public class App {
    public static void main(String[] args) throws IOException {
        TaskStore store = new TaskStore(Path.of("tasks.json"));
        List<Task> tasks = store.load();
        TaskService service = new TaskService(tasks);

        String command = args.length > 0 ? args[0] : "";
        if (command.equals("add") && args.length == 2) {
            Task task = service.add(args[1]);
            store.save(tasks);
            System.out.println("Added " + task.getId() + ": " + task.getTitle());
        } else if (command.equals("list")) {
            if (service.list().isEmpty()) {
                System.out.println("No tasks yet.");
            }
            for (Task task : service.list()) {
                String mark = task.isDone() ? "[x]" : "[ ]";
                System.out.println(task.getId() + " " + mark + " " + task.getTitle());
            }
        } else if (command.equals("done") && args.length == 2) {
            Task task = service.done(Integer.parseInt(args[1]));
            if (task == null) {
                System.out.println("No task with id " + args[1]);
            } else {
                store.save(tasks);
                System.out.println("Done " + task.getId() + ": " + task.getTitle());
            }
        } else {
            System.out.println("Usage: add \"<title>\" | list | done <id>");
        }
    }
}
