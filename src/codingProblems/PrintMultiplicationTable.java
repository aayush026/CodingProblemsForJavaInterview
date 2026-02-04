package codingProblems;

import java.util.Scanner;

public class PrintMultiplicationTable {

	public static void main(String[] args) {
     System.out.println("Enter the number :  ");
		Scanner sc=new Scanner(System.in);
		int input = sc.nextInt();
		int temp=input;
		for(int i=1;i<=10;i++) {
			input=input*i;
			System.out.println("The table is : "+i+" times  is : "+input);
		 input=temp;
		}
		sc.close();
	}

}
