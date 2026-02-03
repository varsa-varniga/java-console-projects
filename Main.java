 import java.time.LocalDateTime;
 import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
 import java.util.Scanner;

 public class Main {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");


    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       TaskScheduler scheduler = new TaskScheduler();

       while(true) {
         System.out.println("\n---- Task Scheduler ----");
         System.out.println("1. Add Task");
         System.out.println("2. View Tasks");
         System.out.println("3. Execute Next Task");
         System.out.println("4. Delete Task");
         System.out.println("5. Exit");
         System.out.println("Choose and option:");


         int choice;
         try {
            choice = Integer.parseInt(sc.nextLine());
         }
         catch (Exception e) {
            System.out.println("Invalid input .Try again. ");
            continue;
                     }
            
                     switch (choice) {
                        case 1:
                            int id;
                            try {
                               System.out.println("Enter Task ID:");
                               //ID validation
                               try {
                                  id = Integer.parseInt((sc.nextLine()));
                               } catch (NumberFormatException e) {
                                   System.out.println("Invalid ID . Must be a number. ");
                                   break;
                               }
                               //early duplicate check
                               if(scheduler.viewAllTasks().stream().anyMatch(t -> t.getId() == id)) {
                                System.out.println("TaskId already exists. Try a different ID");
                                break;
                               }

            
                               System.out.println("Enter task Name: ");
                               String name = sc.nextLine();

                               //Priority validation
                               Priority priority;
            
                               System.out.println("Enter Priority (HIGH/MEDIUM/LOW): ");
                               String priorityInput = sc.nextLine().trim().toUpperCase();
                               try {
                                  priority = Priority.valueOf(priorityInput);
                               } catch (IllegalArgumentException e){
                                System.out.println("Invalid Priority. Must be HIGH,MEDIUM,LOW. ");
                                break;

                            }
                            
                            //Deadline validation
                             System.out.println("Enter Deadline (yyyy-MM-dd HH:MM): ");
                             LocalDateTime deadline;
                             try {
                                deadline = LocalDateTime.parse(sc.nextLine(),FORMATTER);
                             } catch (DateTimeParseException e) {

                                System.out.println("Invalid date/time format. Use yyyy-MM-dd HH:MM");
                                break;
         
                             }

                               Task task = new Task(id, name, priority, deadline);
                               boolean added = scheduler.addTask(task);

                               if(!added){
                                System.out.println("Task ID already exists. ");
                               }
                               else{
                                System.out.println("Task added successfully. ");
                               }
                            }
                              catch(Exception e) {
                                System.out.println("Invalid Input Format. ");
                              }
                              break;
                        case 2:
                            List<Task> tasks = scheduler.viewAllTasks();
                            if(tasks.isEmpty()) {
                                System.out.println("No tasks available. ");
                            }
                            else{
                                tasks.forEach(System.out::println);
                            }
                            break;

                        case 3:
                            Task executed = scheduler.executeNextTask();
                            if(executed == null) {
                                System.out.println("No tasks to execute. ");
                            } else {
                                System.out.println("Executing: "+executed);
                            }
                            break;

                        case 4:
                            System.out.println("Enter Task ID to delete: ");
                            
                            try {
                                int deleteId = Integer.parseInt(sc.nextLine());
                                boolean deleted = scheduler.deleteTask(deleteId);
                                if(deleted) {
                                    System.out.println("Task Deleted");

                                } else {
                                    System.out.println("Task not found");
                                }
                            } catch (Exception e) {
                                System.out.println("Invalid ID. ");

                            }
                            break;

                        case 5:
                            System.out.println("Exiting...");
                            sc.close();
                            return;

                        default:
                            System.out.println("Invalid choice");

         }


       }
    }
 


 }



