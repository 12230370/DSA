//Wap to Stack Implementaion using Linkedlist

import java.util.Scanner;
class Frame{
    static class Node{
        int data;
        Node next;
        public Node(int val){
            this.data=val;
            this.next=null;
        }
    }
    Node top=null;
    void push(){
        int num;
        System.out.println("Enter The data:");
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        Node x=new Node(num);
        if (top==null) {
           top=x;
        }
        else{
            x.next=top;
            top=x;
        }

    }
    void pop(){
        if (top==null) {
            System.out.println("Stack Is Empty");
        }
        else{
            top=top.next;
            System.out.println("Popped Item Is:"+top.data);
        }
    }
    void show(){
        Node temp;
        temp=top;
        while (temp!=null) {
            System.out.println("The Item IS:"+temp.data);
            temp=temp.next;
        }
    }
    void exit(){
        System.out.println("Thank You");
    }
}
class Link {
    public static void main(String args[]) {
        Frame v=new Frame();
        int ch;
        do {
            Scanner ob = new Scanner(System.in);
            System.out.println("1.Push");
            System.out.println("2.Pop");
            System.out.println("3.Show");
            System.out.println("4.Exit");
            System.out.println("Enter Your Choice:");
            ch = ob.nextInt();
            switch (ch) {
                case 1:
                    v.push();
                    break;
                case 2:
                    v.pop();
                    break;
                case 3:
                    v.show();
                    break;
                case 4:
                    v.exit();
                    break;
                default:
                    System.out.println("Enter The Correct Choice:");
                    break;
            }
        } while (ch != 4);
    }
}