//wap to Queue implement using linked list

import java.util.Scanner;

class Wrap {
    static class Node {
        int data;
        Node next;

        public Node(int val) {
            this.data = val;
            this.next = null;
        }
    }

    Node front = null;
    Node rear = null;

    void enqueue() {
        int item;
        System.out.println("Enter The Item:");
        Scanner sc = new Scanner(System.in);
        item = sc.nextInt();
        Node n = new Node(item);
        if (front == null && rear == null) {
            front = n;
            rear = n;
        } else {
            rear.next = n;
            rear = n;
        }
    }

    void dequeue() {
        if (front != null) {
            System.out.println("The Dequeued Item Is: " + front.data);
            front = front.next;
        } else {
            System.out.println("Queue is empty");
        }
    }

    void show() {
        Node temp = front;
        System.out.println("Queue elements:");
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    void exit() {
        System.out.println("Thank You");
    }
}

public class Link2 {
    public static void main(String args[]) {
        Wrap l = new Wrap();
        int ch;
        do {
            Scanner ob = new Scanner(System.in);
            System.out.println("1.Enqueue");
            System.out.println("2.Dequeue");
            System.out.println("3.Show");
            System.out.println("4.Exit");
            System.out.println("Enter Your Choice:");
            ch = ob.nextInt();
            switch (ch) {
                case 1:
                    l.enqueue();
                    break;
                case 2:
                    l.dequeue();
                    break;
                case 3:
                    l.show();
                    break;
                case 4:
                    l.exit();
                    break;
                default:
                    System.out.println("Enter Correct Choice");
            }
        } while (ch != 4);
    }
}