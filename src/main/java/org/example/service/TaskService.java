package org.example.service;

import org.example.model.TaskStatus;

import java.time.LocalDate;

public interface TaskService {

    void addTask(String title, String description, LocalDate deadline);

    void viewTasks();

    void searchTask(int id);

    void updateStatus(int id, TaskStatus status);

    void deleteTask(int id);

    void sortTasks();
}