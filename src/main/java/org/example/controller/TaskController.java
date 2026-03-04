package org.example.controller;

import org.example.model.TaskStatus;
import org.example.service.TaskServiceImpl;

import java.time.LocalDate;

public class TaskController {

    private TaskServiceImpl service = new TaskServiceImpl();

    public void addTask(String title, String description, LocalDate deadline){
        service.addTask(title,description,deadline);
    }

    public void viewTasks(){
        service.viewTasks();
    }

    public void searchTask(int id){
        service.searchTask(id);
    }

    public void updateStatus(int id, TaskStatus status){
        service.updateStatus(id,status);
    }

    public void deleteTask(int id){
        service.deleteTask(id);
    }

    public void sortTasks(){
        service.sortTasks();
    }
}
