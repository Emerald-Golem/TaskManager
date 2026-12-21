import java.util.Scanner;
public class TaskManager {
    public static void main(String[] args) {
        TaskStorage t = new TaskStorage();
        boolean showAll = true;
        Scanner s = new Scanner(System.in);
        while(true){
            if(showAll){
                System.out.print(t);
            }else{
                System.out.println(t.getNext());
            }
            System.out.println("Please enter one of the following numbers to do the corresponding action:");
            System.out.println("1. Add a new item");
            System.out.println("2. Change the priority of an item");
            System.out.println("3. Extend the due date of an item");
            System.out.println("4. Move the due date of an item up");
            System.out.println("5. Remove an item");
            System.out.println("6. if showAll");
            int i = s.nextInt();
            if(i==1){
                System.out.println("Please input the description of the new item: ");
                String desc = s.next();
                System.out.println("Please input the year the task is due: ");
                int y = s.nextInt();
                System.out.println("Please input the month the task is due: ");
                int m = s.nextInt();
                System.out.println("Please input the day the task is due: ");
                int d = s.nextInt();
                System.out.println("Please input the priority of the task (higher is more important):");
                int pri = s.nextInt();
                t.addTask(desc,pri,m,d,y);
            }
            if (i == 2) {
                System.out.println("Please input the index of the task you want to change the priority of: ");
                int index = s.nextInt();
                System.out.println("Please input the new priority of the task: ");
                int pri = s.nextInt();
                t.editTaskPriority(index,pri);
            }
            if(i==3){
                System.out.println("Please input the index of the task you want to extend the due date of: ");
                int index = s.nextInt();
                System.out.println("Please input how much you wish to extend the due date of the task: ");
                int due = s.nextInt();
                t.extendTaskDeadline(index,due);
            }
            if(i==4){
                System.out.println("Please input the index of the task you want to move up the due date of: ");
                int index = s.nextInt();
                System.out.println("Please input how much you wish to move the due date of the task up: ");
                int due = s.nextInt();
                t.removeTimeTask(index,due);
            }
            if(i==5){
                System.out.println("Please input the index of the task you want remove: ");
                int index = s.nextInt();
                t.removeTask(index);
            }
            if(i==6){
                if(showAll){
                    showAll=false;
                }else{
                    showAll=true;
                }
            }
        }
    }
}