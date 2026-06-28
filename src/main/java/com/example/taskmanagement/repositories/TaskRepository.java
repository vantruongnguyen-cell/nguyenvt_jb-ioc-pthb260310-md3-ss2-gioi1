package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.Task;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        for (int i = 1; i <= 10; i++) {
            tasks.add(new Task(
                    (long) i,
                    "Task " + i,
                    "Mô tả cho công việc số " + i,
                    i % 2 == 0 ? "high" : "low",
                    "User " + (i % 3 + 1)
            ));
        }
    }

    public List<Task> findAll() {
        return tasks;
    }
}