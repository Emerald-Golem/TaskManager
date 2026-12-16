public class Task implements Comparable<Task> {
    private String description;
    private int priority;
    private DueDate deadline;

    public Task(String des, int pri, int m, int d, int y){
        this.description = des;
        this.priority = pri;
        this.deadline = new DueDate(m,d,y);
    }

    public void extend(int days){
        deadline.extend(days);
    }

    public void removeTime(int days){
        deadline.removeTime(days);
    }

    public void setPriority(int p){
        priority = p;
    }

    public int getPriority(){
        return priority;
    }

    public int compareTo(Task other){
        if(this.priority> other.priority){
            return this.priority - other.priority;
        }
        if(this.priority< other.priority){
            return other.priority - this.priority;
        }
        return this.deadline.compareTo(other.deadline);
    }

    public String toString(){
        return description + ": " + priority + "\nDue: " + deadline;
    }
}
