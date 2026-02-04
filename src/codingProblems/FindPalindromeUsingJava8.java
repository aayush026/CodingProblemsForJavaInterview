package codingProblems;

import java.util.Arrays;
import java.util.stream.IntStream;

public class FindPalindromeUsingJava8 {
    public static boolean isPalindrome(String input) {
        // WRITE YOUR CORE LOGIC HERE (Java 8 only)
    	Arrays.stream(input.split("//s+")).forEach(System.out::println);
    	Arrays.stream(input.split("//s+"));
    	
    	String reversedString = IntStream.range(0, input.length()).mapToObj(i->input.charAt(input.length()-1-i)).collect(StringBuilder::new,StringBuilder::append,StringBuilder::append).toString();
    	System.out.println(reversedString);
    	
        return false;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Madam"));                     // true
        System.out.println(isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(isPalindrome("Java"));                      // false
    }
}
