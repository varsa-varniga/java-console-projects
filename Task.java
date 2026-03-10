 import java.time.LocalDateTime;

 public class Task {
    private int id;
    private String name;
    private Priority priority;
    private LocalDateTime deadline;
    private long insertionTime;
    private static long counter=0;

    //constructor
    public Task(int id,String name,Priority priority, LocalDateTime deadline){
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.deadline = deadline;
        this.insertionTime = counter++; //System.nanoTime();
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    
    public Priority getPriority() {
        return priority;
    }

    public long getInsertionTime(){
        return insertionTime;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    @Override
    public String toString() {
        return "Task{" +
        "id=" + id +
        ", name='" + name + '\'' +
        ", priority=" + priority +
        ", deadline=" + deadline +
        '}';
    }
  }
