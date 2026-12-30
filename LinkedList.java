
//Wap to create the singly linked list
import java.util.Scanner;

class Creation {
    static class Node {
        int data;
        Node next;

        Node(int val) {
            this.data = val;
            this.next = null;
        }
    }

    Node head = null;

    public void Create() {
        int c;
        int ch;
        int data;
        do {
            System.out.println("Enter The Datas");
            Scanner sc = new Scanner(System.in);
            data = sc.nextInt();
            Node newnode = new Node(data);
            if (head == null) {
                head = newnode;
            } else {
                System.out.println("Enter 1 to add beggining,2 to add at end,3 add at specific position");
                c = sc.nextInt();
                switch (c) {
                    case 1:
                        newnode.next = head;
                        head = newnode;
                        break;
                    case 2:
                        Node temp;
                        temp = head;
                        while (temp.next != null) {
                            temp = temp.next;
                        }  
                        temp.next = newnode;
                        break;
                    case 3:
                        int p;
                        Node temp1 = head;
                        System.out.println("Enter The Position You Want to Insert:");
                        p = sc.nextInt();
                        for (int i = 0; i < (p - 1); i++) {
                            temp1 = temp1.next;
                        }
                        newnode.next = temp1.next;
                        temp1.next = newnode;
                        break;
                    default:
                        System.out.println("Enter Correct Choice:");
                        break;
                }

            }
            System.out.println("Press 1 to add new node");
            ch = sc.nextInt();
        } while (ch == 1);
    }

    public void Traversal() {
        Node temp;
        temp = head;
        if (head == null) {
            System.out.println("LinkedList Not Exist");
        }
        while (temp != null) {
            System.out.println("The data is:" + temp.data);
            temp = temp.next;
        }
    }

}

public class LinkedList {
    public static void main(String args[]) {
        Creation ob = new Creation();
        ob.Create();
        ob.Traversal();
    }
}