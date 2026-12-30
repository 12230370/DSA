import java.util.Scanner;

public class TaskScheduling {
    String add[] = new String[90];
    int front = -1;
    int rear = -1;

    void AddTask() {
        int ch;
        double time;
        do {
            if (rear == 19) {
                System.out.println("Over Flow...");
            } else {
                if (front == -1) {
                    front = 0;
                }
                String task;
                System.out.println("Enter The Task");
                Scanner sc = new Scanner(System.in);
                task = sc.next();
                rear++;
                add[rear] = task;
                System.out.println("Enter The Time:");
                Scanner u = new Scanner(System.in);
                time = u.nextDouble();
            }
            System.out.println("Do You Want To Add More Task");
            System.out.println("1.Yes");
            System.out.println("2.No");
            System.out.println("Enter Your Choice:");
            Scanner in = new Scanner(System.in);
            ch = in.nextInt();
        } while (ch == 1);
    }

    void RemoveTask() {
        int chk = 0;
        do {
            if (front == -1 || front > rear) {
                System.out.println("Underflow");
            } else {
                int taskNumber;
                System.out.println("Enter The Task Number for Removing:");
                Scanner sc = new Scanner(System.in);
                taskNumber = sc.nextInt();
                if (taskNumber < 0 || taskNumber > rear) {
                    System.out.println("Cannot be Removed");
                } else {
                    System.out.println("The Task Which Is Removed: " + add[taskNumber]);
                    // Shift elements to the left to fill the gap
                    for (int i = taskNumber; i < rear; i++) {
                        add[i] = add[i + 1];
                    }
                    rear--;
                    if (front > rear) { // Reset front and rear pointers if the queue becomes empty
                        front = -1;
                        rear = -1;
                    }
                }
            }
            if (front == -1 && rear == -1) {
                System.out.println("null");
            } else {
                System.out.println("Do You Want To Remove More Task:");
                System.out.println("1.Yes");
                System.out.println("2.No");
                System.out.println("Enter Your Choice:");
                Scanner ik = new Scanner(System.in);
                chk = ik.nextInt();
            }
        } while (chk == 1);
    }

    void Show() {
        if (front == -1) {
            System.out.println("No tasks to show.");
            return;
        }
        System.out.println("Tasks:");
        for (int i = front; i <= rear; i++) {
            System.out.println(add[i]);
        }
    }

    void exit() {
        System.out.println("Thank You");
    }

    public static void main(String[] args) {
        int ch;
        do {
            System.out.println("1.Add Task:");
            System.out.println("2.Remove Task:");
            System.out.println("3.Show All Task:");
            System.out.println("4.Exit");
            System.out.println("Enter Your Choice:");
            Scanner sc = new Scanner(System.in);
            ch = sc.nextInt();
            TaskScheduling task=new TaskScheduling();
            switch (ch) {
                case 1 -> task.AddTask();
                case 2 -> task.RemoveTask();
                case 3 -> task.Show();
                case 4 -> task.exit();
                default -> System.out.println("Enter Correct Choice");
            }
        } while (ch != 4);
    }
}
