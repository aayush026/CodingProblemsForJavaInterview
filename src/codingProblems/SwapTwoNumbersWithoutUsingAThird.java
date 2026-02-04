package codingProblems;

public class SwapTwoNumbersWithoutUsingAThird {
	public static int[] swap(int a, int b) {
		// WRITE YOUR CORE LOGIC HERE
		/*
		 * a=a+b; b=a-b; a=a-b;
		 */

		/*
		 * int temp; temp=a; a=b; b=temp;
		 * 
		 */
                a=a+b;
                b=a-b;
                a=a-b;
                
		return new int[] { a, b };
	}

	public static void main(String[] args) {
		int[] result = swap(5, 10);
		System.out.println("a = " + result[0] + ", b = " + result[1]);

		result = swap(-3, 7);
		System.out.println("a = " + result[0] + ", b = " + result[1]);
	}
}
