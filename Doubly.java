
//Wap to create the doubly linked list
import java.util.Scanner;

class Organise {
    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int val) {
            this.data = val;
            this.next = null;
            this.prev = null;
        }
    }

    Node head = null;
    Node tail = null;

    public void Creating() {
        int ch;
        int data;
        do {
            System.out.println("Enter The Datas");
            Scanner sc = new Scanner(System.in);
            data = sc.nextInt();
            Node newnode = new Node(data);
            if (head == null) {
                head = newnode;
                tail = newnode;
            } else {
                head.prev = newnode;
                newnode.next = head;
                head = newnode;
            }
            System.out.println("Press 1 For new data");
            ch = sc.nextInt();
        } while (ch == 1);
    }

    public void Traverse() {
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

public class Doubly {
    public static void main(String args[]) {
        Organise ob = new Organise();
        ob.Creating();
        ob.Traverse();
    }
}