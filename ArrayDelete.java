import java.util.Scanner;

public class ArrayDelete {
    public static void main(String args[]) {
        int arr[] = new int[30];
        int i, n, pos;
        int p = arr.length;
        System.out.println("Enter The Size Of Array:");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        if (n > p) {
            System.out.println("Enter A valid Size");
        } else {
            System.out.println("Enter The Elements Inside Array:");
            for (i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("The Elements Inside Array is:");
            for (i = 0; i < n; i++) {
                System.out.println("" + arr[i]);
            }
        }
        System.out.println("Enter The Position Where You Want To Delete Data");
        pos = sc.nextInt();
        for (i = pos - 1; i < n; i++) {
            arr[i - 1] = arr[i];
        }
        n--;
        System.out.println("The New Array Elements Are:");
        for (i = 0; i <= n; i++) {
            System.out.println("" + arr[i]);
        }
    }
}