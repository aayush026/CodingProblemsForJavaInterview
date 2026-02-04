package strings;

import java.util.Arrays;

public class StringCompression {

	public static int compress(char[] chars) {
	    int write = 0; // index to write compressed result
	    int read = 0;  // index to read original array

	    while (read < chars.length) {
	        char currentChar = chars[read];
	        int count = 0;

	        // Count consecutive characters
	        while (read < chars.length && chars[read] == currentChar) {
	            read++;
	            count++;
	        }

	        // Write the character
	        chars[write++] = currentChar;

	        // Write the count if > 1
	        if (count > 1) {
	            for (char c : String.valueOf(count).toCharArray()) {
	                chars[write++] = c;
	            }
	        }
	    }

	    return write;
	}

    public static void main(String[] args) {

        char[] chars1 = {'a','a','b','b','c','c','c'};
        int len1 = compress(chars1);
        System.out.println(len1);
        System.out.println(Arrays.toString(Arrays.copyOf(chars1, len1)));
        // Expected: [a, 2, b, 2, c, 3]

        char[] chars2 = {'a'};
        int len2 = compress(chars2);
        System.out.println(len2);
        System.out.println(Arrays.toString(Arrays.copyOf(chars2, len2)));
        // Expected: [a]

        char[] chars3 = {'a','b','b','b','b','b','b','b','b','b','b','b','b'};
        int len3 = compress(chars3);
        System.out.println(len3);
        System.out.println(Arrays.toString(Arrays.copyOf(chars3, len3)));
        // Expected: [a, b, 1, 2]
    }
}
