import java.util.Scanner;

class insert {
    public static void main(String[] args) {
        int a[] = { 7, 3, 6, 7, 9, 5 };
        int i, j;
        int l = a.length;
        for (i = 1; i < a.length; i++) {
            int key = a[i]; //for temporary value key=(temp)
            j = i - 1; // for decrement
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;

            for (int k : a) {
                System.out.println(k);
            }
        }

    }
}