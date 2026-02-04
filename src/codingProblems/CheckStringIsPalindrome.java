package codingProblems;

public class CheckStringIsPalindrome {

	 public static boolean isPalindrome(String s) {
//         StringBuilder sb=new StringBuilder();
//         char[] charArray = s.toCharArray();
//         for(int i=charArray.length-1;i>=0;i--) {
//        	 sb.append(charArray[i]);
//         }
//         
//		 return s.equals(sb.toString());
		 
		 StringBuilder sb = new StringBuilder(s);
		    return s.equals(sb.reverse().toString());
	    }

	    public static void main(String[] args) {
	        System.out.println(isPalindrome("madam"));    // true
	        System.out.println(isPalindrome("racecar")); // true
	        System.out.println(isPalindrome("hello"));   // false
	        System.out.println(isPalindrome("a"));       // true
	    }

}

/*
 * Ways to compare two strings are equal or not in java
 1. using equals() method
 2. using equalsIgnoreCase() method
 3. using compareTo() method
 4. using compateToIgnoreCase()
 5. using Object.equals() method
 * */
 