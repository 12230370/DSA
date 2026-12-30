class Compute {

    public static void rotate(int arr[], int n) {
        int ar[] = new int[n];
        ar[0] = arr[n - 1];
        for (int i = 1; i < n; i++) {
            ar[i] = arr[i - 1];
        }
        for (int i = 0; i < n; i++) {
            arr[i] = ar[i];
        }
        System.out.println("The Array Is:");
        for (int k : arr) {
            System.out.println(k);
        }
    }

    public static void main(String args[]) {
        int rot[] = { 1, 2, 3, 4, 5, 6 };
        rotate(rot, 6);
    }
}