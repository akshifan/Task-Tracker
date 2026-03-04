package org.example.util;

import org.example.model.Task;
import org.example.model.TaskStatus;
import org.example.repository.TaskRepository;
import org.example.repository.TaskRepositoryImpl;

import java.util.List;

public class ReportGenerator {
    public static void generateReport(){

        TaskRepositoryImpl repo = new TaskRepositoryImpl();

        List<Task> tasks = repo.getAllTasks();

        int done=0,doing=0,yet=0;

        for(Task t:tasks){

            if(t.getStatus()== TaskStatus.DONE)
                done++;

            else if(t.getStatus()==TaskStatus.DOING)
                doing++;

            else
                yet++;
        }

        System.out.println("Completed: "+done);
        System.out.println("Doing: "+doing);
        System.out.println("Yet To Do: "+yet);
    }
}
