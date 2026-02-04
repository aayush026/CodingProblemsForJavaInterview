package codingProblems;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingCharInString {
// using character array approach
	public static char firstNonRepeatingChar(String s) {
		Map<Character,Integer>map=new LinkedHashMap<>();
          for(char ch:s.toCharArray()) {
        	  map.put(ch, map.getOrDefault(ch, 0)+1);
          }
		for(Map.Entry<Character,Integer> entry:map.entrySet()) {
			if (entry.getValue()==1) {
				return entry.getKey();
			}
		}
//	    int[] freq = new int[26];
//	    for (char c : s.toCharArray()) {
//	        freq[c - 'a']++;
//	    }
//	    System.out.println("array : "+Arrays.toString(freq));
//	    for (char c : s.toCharArray()) {
//	        if (freq[c - 'a'] == 1) {
//	            return c;
//	        }
//	    }
	    return '#';
	}


	public static void main(String[] args) {
		System.out.println(firstNonRepeatingChar("leetcode")); // l
		System.out.println(firstNonRepeatingChar("aabbcc")); // #
		System.out.println(firstNonRepeatingChar("swiss")); // w
		System.out.println(firstNonRepeatingChar("a")); // a
	}
}
