package codingProblems;

import java.util.Arrays;

public class MoveAllNonNegativeToStartOfArray {
	public static void main(String[] args) {
		int arr[] = { 2, 1, 12, -2, -4, -6 };
		startProcess(arr);

	}

	private static void startProcess(int[] arr) {
		int counter = 0;
		int index = 0;
		int newArr[] = new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < 0) {
				newArr[index] = arr[i];
				counter++;
				index++;
			}
		} // after this loop all negative numbers are moved to the start
		System.out.println("new array : " + Arrays.toString(newArr));
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 0) {
				newArr[counter] = arr[i];
				counter++;
			} // after this all non-negative numbers are added to the array after the negative
				// numbers
		}
	}
}
