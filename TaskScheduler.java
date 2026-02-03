import java.util.*;
import java.time.LocalDateTime;

public class TaskScheduler {

    private Map<Integer, Task> taskById;
    private Queue<Task> taskQueue;

    public  TaskScheduler() {
        this.taskById = new HashMap<>();

        this.taskQueue = new PriorityQueue<>(
            (t1, t2) -> {
                //Higher Priority first
                int priorityCompare = t1.getPriority().ordinal() - t2.getPriority().ordinal();
                if(priorityCompare!=0){
                    return priorityCompare;
                }
                //Earlier deadline first
                int deadlineCompare = t1.getDeadline().compareTo(t2.getDeadline());
                if(deadlineCompare!=0){
                    return deadlineCompare;
                }

                //tie breaker : insertion time
                return Long.compare(t1.getInsertionTime(),t2.getInsertionTime());
            }
        );
    }

    public boolean addTask(Task task) {
        if(taskById.containsKey(task.getId())){
            return false;
        }
        taskById.put(task.getId(),task);
        taskQueue.offer(task);
        return true;
    }

    public boolean deleteTask(int taskId) {
        Task task = taskById.remove(taskId);
        if(task == null){
            return false;
        }
        taskQueue.remove(task);//O(n)
        return true;

    }

    public Task executeNextTask() {
        if(taskQueue.isEmpty()) {
            return null;
        }
        Task task = taskQueue.poll();
        taskById.remove(task.getId());
        return task;
    }

    public List<Task> viewAllTasks() {
        return new ArrayList<>(taskQueue);
    }

    public boolean isEmpty() {
        return taskQueue.isEmpty();
    }   
}
