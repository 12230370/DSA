import java.util.Scanner;

public class Queue {
    int q[] = new int[10];
    int rear = -1;
    int front = -1;

    void enqueue() {
        int data;
        if (rear == 9) {
            System.out.println("Over Flow...");
        } else {
            if (front == -1) {
                front = 0;
            }
            System.out.println("Enter The Element:");
            Scanner x = new Scanner(System.in);
            data = x.nextInt();
            rear++;
            q[rear] = data;
        }
    }

    void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Under Flow..");
        } else {
            System.out.println("Dequed Item Is:" + q[front]);
        }
    }

    void display() {
        if (front == -1) {
            System.out.println("Queue Is Empty");
        } else {
            System.out.println("The elements are:");
            for (int i = front; i < rear; i--) {
                System.out.println("" + q[i]);
            }
        }
    }

    void exit() {
        System.out.println("Thank You");
    }

    public static void main(String args[]) {
        Queue o = new Queue();
        int ch;
        do {
            Scanner ob = new Scanner(System.in);
            System.out.println("1.Enqueue");
            System.out.println("2.Dequeue");
            System.out.println("3.Display");
            System.out.println("4.Exit");
            System.out.println("Enter Your Choice:");
            ch = ob.nextInt();
            switch (ch) {
                case 1:
                    o.enqueue();
                    break;
                case 2:
                    o.dequeue();
                    break;
                case 3:
                    o.display();
                    break;
                case 4:
                    o.exit();
                    break;
                default:
                    System.out.println("Enter The Correct Choice:");
                    break;
            }
        } while (ch != 4);
    }
}
