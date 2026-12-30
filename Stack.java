import java.util.*;
public class Stack {
    static int stack[]=new int[5];
    static int top=-1;
    public static void push(){
        int item;
        if(top==4){
            System.out.println("Stack Is Empty");
        }
        else{
            System.out.println("Put Elements Inside Stack");
            Scanner sc=new Scanner(System.in);
            item=sc.nextInt();
            top++;
            stack[top]=item;
        }
    }
   static  public void pop(){
        if(top==-1){
            System.out.println("Stack Is Empty");
        }
        else{
            System.out.println("Popped Item Is "+stack[top]);
            top--;
        }
    }
    static public void show(){
        int i;
        if(top>=1){
            System.out.println("Stack Elements Are");
            for(i=top;i>=0;i--){
                System.out.println(""+stack[i]);
            }
        }
        else{
            System.out.println("Stack Is Empty");
        }
    }
    public static void exit(){
        System.out.println("Thanks");
    }
    public static void main(String args[]){
        int ch;
        do {
            Scanner ob=new Scanner(System.in);
            System.out.println("1.Push");
            System.out.println("2.Pop");
            System.out.println("3.Show");
            System.out.println("4.Exit");
            System.out.println("Enter Your Choice:");
            ch=ob.nextInt();
            switch(ch){
                case 1: push();
                break;
                case 2: pop();
                break;
                case 3: show();
                break;
                case 4: exit();
                break;
                default:System.out.println("Enter The Correct Choice:");
                break;
            }
        } while (ch!=4);
    }
}