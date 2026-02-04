package strings;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {

	public static int lengthOfLongestSubstring(String s) {

	    Set<Character> set = new HashSet<>();
	    int left = 0;
	    int maxLength = 0;

	    for (int right = 0; right < s.length(); right++) {
	        char ch = s.charAt(right);

	        while (set.contains(ch)) {
	            set.remove(s.charAt(left));
	            left++;
	        }

	        set.add(ch);
	        maxLength = Math.max(maxLength, right - left + 1);
	    }

	    return maxLength;
	}


    public static void main(String[] args) {

        System.out.println(lengthOfLongestSubstring("abcabcbb")); // Expected: 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // Expected: 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // Expected: 3
        System.out.println(lengthOfLongestSubstring(""));         // Expected: 0
    }
}
