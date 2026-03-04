package org.example.service;

import org.example.model.Task;
import org.example.model.TaskStatus;
import org.example.repository.TaskRepositoryImpl;
import org.example.util.InputValidator;
import org.example.util.LoggerUtil;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.Comparator;
import java.util.List;

public class TaskServiceImpl implements TaskService {

    private TaskRepositoryImpl repository = new TaskRepositoryImpl();

    @Override
    public void addTask(String title, String description, LocalDate deadline) {

        try{

            InputValidator.validateTitle(title);

            Task task = new Task(title,description,TaskStatus.YET_TO_DO,deadline);

            repository.addTask(task);

            LoggerUtil.logger.info("Task added");

            System.out.println("Task added successfully");

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void viewTasks() {

        List<Task> tasks = repository.getAllTasks();

        if(tasks.isEmpty()){
            System.out.println("No tasks found");
            return;
        }

        LocalDate today = LocalDate.now();
        int count = 1;
        for(Task t:tasks){

            System.out.println("---------------");
            System.out.println("Task Number: " + count++);
            System.out.println("ID: "+t.getId());
            System.out.println("Title: "+t.getTitle());
            System.out.println("Description: "+t.getDescription());
            System.out.println("Status: "+t.getStatus());
            System.out.println("Deadline: "+t.getDeadline());

            String status = t.getStatus().toString();
            if (t.getDeadline()!=null && t.getDeadline().isBefore(today) && t.getStatus()!=TaskStatus.DONE){
                status = "OVERDUE";
            }
                System.out.println("Status : "+status);
        }
    }

    @Override
    public void searchTask(int id) {

        Task task = repository.findTaskById(id);

        if(task==null){
            System.out.println("Task not found");
            return;
        }

        System.out.println("Title: "+task.getTitle());
        System.out.println("Description: "+task.getDescription());
        System.out.println("Status: "+task.getStatus());
    }

    @Override
    public void updateStatus(int id, TaskStatus status) {

        boolean updated = repository.updateStatus(id,status);

        if(updated)
            System.out.println("Task updated");
        else
            System.out.println("Task not found");
    }

    @Override
    public void deleteTask(int id) {

        boolean deleted = repository.deleteTask(id);

        if(deleted)
            System.out.println("Task deleted");
        else
            System.out.println("Task not found");
    }

    @Override
    public void sortTasks() {

        List<Task> tasks = repository.getAllTasks();

        tasks.sort(Comparator.comparing(Task::getTitle));

        for(Task t:tasks){

            System.out.println(t.getId()+" "+t.getTitle()+" "+t.getStatus());
        }
    }
}
