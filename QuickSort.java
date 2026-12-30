public class QuickSort {
    public static int parti(int arr[], int lb, int up) {
        int pi = arr[lb];
        int start = lb;
        int end = up;
        while (start <= end) {
            while (start <= end && arr[start] <= pi) {
                start++;
            }
            while (start <= end && arr[end] > pi) {
                end--;
            }
            if (start < end) {
                int temp = 0;
                temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
            }
        }
        int rw=0;
        rw = arr[lb];
        arr[lb] = arr[end];
        arr[end] = rw;
        return end;
    }

    public static void quicksort(int arr[], int lb, int up) {
        if (lb < up) {
            int loc = parti(arr, lb, up);
            quicksort(arr, lb, loc - 1);
            quicksort(arr, loc + 1, up);
        }
    }

    public static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = { 10, 7, 8, 9, 1 };
        int n = arr.length;
        quicksort(arr, 0, n - 1);
        System.out.println("Sorted array:");
        printArr(arr);
    }
}
