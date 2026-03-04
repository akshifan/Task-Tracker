package org.example;

import org.example.controller.TaskController;
import org.example.model.TaskStatus;
import org.example.util.ReportGenerator;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskController controller = new TaskController();

        while(true){

            System.out.println("\n==== TODO APPLICATION ====");
            System.out.println("1 Add Task");
            System.out.println("2 View Tasks");
            System.out.println("3 Search Task");
            System.out.println("4 Update Status");
            System.out.println("5 Delete Task");
            System.out.println("6 Sort Tasks");
            System.out.println("7 Generate Report");
            System.out.println("8 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Deadline (YYYY-MM-DD): ");
                    String dateInput = sc.nextLine();

                    LocalDate deadline = LocalDate.parse(dateInput);

                    controller.addTask(title,desc,deadline);
                    break;

                case 2:
                    controller.viewTasks();
                    break;

                case 3:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    controller.searchTask(id);
                    break;

                case 4:

                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();

                    System.out.println("1 DONE");
                    System.out.println("2 DOING");
                    System.out.println("3 YET_TO_DO");

                    int s = sc.nextInt();

                    TaskStatus status =
                            (s==1)?TaskStatus.DONE:
                                    (s==2)?TaskStatus.DOING:
                                            TaskStatus.YET_TO_DO;

                    controller.updateStatus(uid,status);
                    break;

                case 5:

                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Type YES to confirm deletion:");

                    String confirm = sc.nextLine();

                    if(confirm.equalsIgnoreCase("YES"))
                        controller.deleteTask(did);
                    else
                        System.out.println("Deletion cancelled");

                    break;

                case 6:
                    controller.sortTasks();
                    break;

                case 7:
                    ReportGenerator.generateReport();
                    break;

                case 8:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}