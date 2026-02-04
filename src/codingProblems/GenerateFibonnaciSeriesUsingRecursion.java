package codingProblems;

public class GenerateFibonnaciSeriesUsingRecursion {

	public static void main(String[] args) {
		generateFibonacci(20);
	}
	
	public static int[] generateFibonacci(int n) {
	    int[] result = new int[n];
	    for (int i = 0; i < n; i++) {
	        result[i] = fib(i);
	    }
	    return result;
	}

	
	
	private static int fib(int n) {
	    if (n == 0) return 0;
	    if (n == 1) return 1;
	    return fib(n - 1) + fib(n - 2);
	}

}
