package com.techframer.tasktrack;

import java.util.List;

/**
 * The rules of the to-do list: add a task, list the tasks, mark one as done.
 */
public class TaskService {
    private final List<Task> tasks;

    public TaskService(List<Task> tasks) {
        this.tasks = tasks;
    }

    public Task add(String title) {
        Task task = new Task(tasks.size() + 1, title);
        tasks.add(task);
        return task;
    }

    public List<Task> list() {
        return tasks;
    }

    public Task done(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markDone();
                return task;
            }
        }
        return null;
    }
}
