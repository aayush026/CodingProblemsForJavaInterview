package codingProblems;

import java.util.Arrays;

public class MoveAllZerosToEndOfArray {
	public static void main(String[] args) {
		int[] arr = { 10, 0, 20, 0, 40, 0, 50 };

		moveZeroes(arr);

	}

	private static void moveZeroes(int[] arr) {
		int[] newArray = new int[arr.length];
		int index = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 0) {
				newArray[index] = arr[i];
				index++;
			}
		}
		System.out.println(Arrays.toString(newArray));
	}
}
