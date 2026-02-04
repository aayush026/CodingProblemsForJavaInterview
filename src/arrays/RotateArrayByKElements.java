package arrays;

import java.util.Arrays;

public class RotateArrayByKElements {

	public static void main(String[] args) {
		int[] nums1 = { 1, 2, 3, 4, 5, 6, 7 };
		rotate(nums1, 3);
		System.out.println(Arrays.toString(nums1)); // [5,6,7,1,2,3,4]

		int[] nums2 = { -1, -100, 3, 99 };
		rotate(nums2, 2);
		System.out.println(Arrays.toString(nums2)); // [3,99,-1,-100]
	}

	private static void rotate(int[] nums, int rotationIndex) {
		int length = nums.length;
		rotationIndex = rotationIndex % length;
		reverse(nums, 0, length - 1);
		reverse(nums, 0, rotationIndex - 1);
		reverse(nums, rotationIndex , length - 1);
	}

	private static void reverse(int[] nums, int left, int right) {
		while (left < right) {
			int temp = nums[left];
			nums[left] = nums[right];
			nums[right] = temp;
			left++;
			right--;
		}
	}
}
