public class MergeSort {

    void sort(int arr[], int lb, int up) {
        if (lb < up) {
            int mid = (lb + up) / 2;
            sort(arr, lb, mid);
            sort(arr, mid + 1, up);
            merge(arr, lb, mid, up);
        }
    }

    void merge(int arr[], int lb, int up, int mid) {
        int i, j, k;
        int b[] = new int[30];
        i = lb;
        j = mid + 1;
        k = lb;
        while (i <= mid && j <= up) {
            if (arr[i] <= arr[j]) {
                b[k] = arr[i];
                i++;
                k++;
            } else {
                b[k] = arr[j];
                j++;
                k++;
            }
        }
        if (i > mid) {
            while (j <= up) {
                b[k] = arr[j];
                j++;
                k++;
            }
        } else {
            while (i <= mid) {
                b[k] = arr[i];
                i++;
                k++;
            }
        }
        for (k = lb; k < up; k++) {
            arr[k] = b[k];
        }
    }

    static void printArray(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; ++i)
            System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = { 1, 23, 5, 66, 21 };
        System.out.println("Given Array");
        printArray(arr);
        MergeSort ob = new MergeSort();
        ob.sort(arr, 0, arr.length - 1);
        System.out.println("Sorted array");
        printArray(arr);
    }
}