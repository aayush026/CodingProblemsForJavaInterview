package hashMap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TwoSumHashMap {
	   public static int[] twoSum(int[] nums, int target) {
		   	Map<Integer,Integer> hashMap = new HashMap<>();
		   	for(int i=0;i<nums.length;i++) {
		   		hashMap.put(nums[i], i);
		   	}
		   	List<Integer> list=new ArrayList<>();
            for(Map.Entry entry:hashMap.entrySet()) {
            	Integer key =(Integer) entry.getKey();
            	if(hashMap.containsKey(target-key)) {
            		list.add((Integer)hashMap.get(key));
            	}
            }
		   	
		   	System.out.println("hashMap : "+hashMap);
		   return new int[]{};
	    }

	    public static void main(String[] args) {

	        int[] nums1 = {2, 7, 11, 15};
	        System.out.println(Arrays.toString(twoSum(nums1, 9)));
	        // Expected: [0, 1]

	        int[] nums2 = {3, 2, 4};
	        System.out.println(Arrays.toString(twoSum(nums2, 6)));
	        // Expected: [1, 2]

	        int[] nums3 = {3, 3};
	        System.out.println(Arrays.toString(twoSum(nums3, 6)));
	        // Expected: [0, 1]
	    }
}
