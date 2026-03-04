package org.example.repository;

import org.example.model.Task;
import org.example.model.TaskStatus;

import java.util.List;

public interface TaskRepository {

    void addTask(Task task);

    List<Task> getAllTasks();

    Task findTaskById(int id);

    boolean updateStatus(int id, TaskStatus status);

    boolean deleteTask(int id);
}