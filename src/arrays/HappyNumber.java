package arrays;

import java.util.HashSet;
import java.util.Set;

public class HappyNumber {
	/*A happy number is a number defined by the following process:

Start with any positive integer.

Replace the number by the sum of the squares of its digits.

Repeat the process until:

The number equals 1 (happy number), or

It loops endlessly in a cycle that does not include 1.

Return true if the number is a happy number, otherwise return false.*/

    public static boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();

        while (n != 1) {
            if (seen.contains(n)) {
                return false; // cycle detected
            }

            seen.add(n);
            n = getSumOfSquares(n);
        }
        return true;
    }

    private static int getSumOfSquares(int n) {
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n = n / 10;
        }
        return sum;
    }

    public static void main(String[] args) {

        System.out.println(isHappy(19)); // true
        System.out.println(isHappy(2));  // false
        System.out.println(isHappy(1));  // true
        System.out.println(isHappy(7));  // true
        System.out.println(isHappy(20)); // false
    }
}
