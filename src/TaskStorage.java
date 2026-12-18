import java.util.LinkedList;

public class TaskStorage {
    private LinkedList<Task> taskList;

    public TaskStorage(){
        taskList = new LinkedList<>();
    }

    public void addTask(String desc, int pri, int m, int d, int y){
        taskList.add(new Task(desc,pri,m,d,y));
        sortList();
    }

    public void removeTask(int index){
        taskList.remove(index);
        sortList();
    }

    public void editTaskPriority(int index, int newPriority){
        taskList.get(index).setPriority(newPriority);
        sortList();
    }

    public void extendTaskDeadline(int index, int days){
        taskList.get(index).extend(days);
        sortList();
    }

    public void removeTimeTask(int index, int days){
        taskList.get(index).removeTime(days);
        sortList();
    }

    public Task getNext(){
        return taskList.getFirst();
    }

    public void sortList(){
        for(int i = 0; i< taskList.size()-1;i++){
            Task temp = taskList.get(i);
            int tempIndex = i;
            for(int j=i+1; j< taskList.size();j++){
                if(taskList.get(j).compareTo(taskList.get(i))<0){
                    temp=taskList.get(j);
                    tempIndex = j;
                }
            }
            taskList.set(tempIndex,taskList.get(i));
            taskList.set(i,temp);
        }
    }

    public String toString(){
        String s = "";
        for(int i = 0; i<taskList.size(); i++){
            s+=taskList.get(i) + "\n\n";
        }
        return s;
    }
}
