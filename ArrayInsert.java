import java.util.Scanner;

public class ArrayInsert {
    public static void main(String args[]) {
        int arr[] = new int[30];
        int i, n, pos, info;
        int p = arr.length;
        System.out.println("Enter The Size Of Array:");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        if (n > p) {
            System.out.println("Invalid Choice");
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
        System.out.println("Enter The Position Where You Want To Store Data");
        pos = sc.nextInt();
        System.out.println("Enter The Data To Store");
        info = sc.nextInt();
        for (i = n - 1; i >= pos - 1; i--) {
            arr[i + 1] = arr[i];
        }
        arr[pos - 1] = info;
        n++;
        System.out.println("The New Array Elements Are:");
        for (i = 0; i <= n; i++) {
            System.out.println("" + arr[i]);
        }
    }
}