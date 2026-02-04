package codingProblems;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindMedianOfAnArray {

    public static double findMedian(int[] nums) {
//        // WRITE YOUR CORE LOGIC HERE
////    	List<Integer> collect = Arrays.stream(nums).boxed().sorted().collect(Collectors.toList());
//    	int sum=0;
//         for(int i=0;i<nums.length;i++) {
//        	 sum+=nums[i];
//         }
//         System.out.println("sum : "+sum);
//         
//    	return (sum/(nums.length));
//    	//    	return Arrays.stream(nums).average().getAsDouble();
////    	return collect.get(collect.size()/2);
    	
    	Arrays.sort(nums);
    	int n=nums.length;
    	if(n%2!=0) {
    		return nums[n/2];
    	}else{
    	   return (nums[n/2-1]+nums[n/2])/2.0;
    	}
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 1, 2};
        System.out.println(findMedian(nums1)); // Expected: 2.0

        int[] nums2 = {4, 1, 2, 3};
        System.out.println(findMedian(nums2)); // Expected: 2.5
    }
}
