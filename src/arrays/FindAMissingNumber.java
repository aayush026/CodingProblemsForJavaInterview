package arrays;

import java.util.Arrays;

public class FindAMissingNumber {

    public static int findMissingNumber(int[] nums) {
//    	  int xor = nums.length;
//    	  	int index=0;
//    	    for (int i = 0; i < nums.length; i++) {
//    	        xor ^= i ^ nums[i];
//    	    }
//    	    System.out.println("index : "+index);
//    	    return xor;
    	 int n = nums.length;

    	    int expectedSum = n * (n + 1) / 2;

    	    int actualSum = 0;
    	    for (int num : nums) {
    	        actualSum += num;
    	    }

    	    return expectedSum - actualSum;
    }

    public static void main(String[] args) {

        int[] nums1 = {3, 0, 1};
        System.out.println(findMissingNumber(nums1)); // Expected: 2

        int[] nums2 = {0, 1};
        System.out.println(findMissingNumber(nums2)); // Expected: 2

        int[] nums3 = {9,6,4,2,3,5,7,0,1};
        System.out.println(findMissingNumber(nums3)); // Expected: 8
    }
}
