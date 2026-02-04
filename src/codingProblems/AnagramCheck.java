package codingProblems;

import java.util.HashMap;
import java.util.Map;

public class AnagramCheck {
	   public static boolean areAnagrams(String s, String t) {
		   Map<Character,Integer> map=new HashMap<>();
		   Map<Character,Integer> map2=new HashMap<>();
		   for(char ch:s.toCharArray() ) {
			   map.put(ch, map.getOrDefault(ch, 0)+1);
		   }
		   for(char ch1:t.toCharArray()) {
			   map2.put(ch1, map2.getOrDefault(ch1, 0)+1);

		   }
	        return map.equals(map2);
	    }

	    public static void main(String[] args) {
	        System.out.println(areAnagrams("listen", "silent")); // true
	        System.out.println("**************");
	        System.out.println(areAnagrams("rat", "car"));       // false
	        System.out.println("**************");
	        System.out.println(areAnagrams("aabbcc", "abcabc")); // true
	        System.out.println("**************");
	        System.out.println(areAnagrams("hello", "bello"));  // false
	        System.out.println("**************");
	    }
}
