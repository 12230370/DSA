
// Java implementation of the above approach
import java.io.*;
import java.util.*;

class ExchangeSort {

	// Function for Exchange sort in Ascending order
	static void exchangeSort(int[] num, int size) {
		int i, j, temp;
		for (i = 0; i < size - 1; i++) {

			// Outer Loop
			for (j = i + 1; j < size; j++) {

				// Inner Loop
				// Sorting into ascending order if previous
				// element bigger than next element we swap
				// to make it in ascending order
				if (num[i] > num[j]) {

					// Swapping
					temp = num[i];
					num[i] = num[j];
					num[j] = temp;
				}
			}
		}
	}

	public static void main(String[] args) {
		int[] arr = { 5, 1, 4, 2, 8 };

		// Function call
		exchangeSort(arr, 5);
		for (int i : arr) {
			System.out.print(i + " ");
		}
	}
}

// This code is contributed by sankar.
