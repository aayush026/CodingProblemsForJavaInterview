package codingProblems;

import java.util.Arrays;

public class CompareTwoStringsWithoutBuiltInMethods {

	public static void main(String[] args) {

		String str1="Sandeepss";
		String str2="Sandeep";
		
		
		
		String[] split = str1.split(" "); // this handles single space 
		System.out.println("split : "+Arrays.toString(split));
		
		String[] split2 = str1.split("\\s+"); // this handles multipel spaces

		System.out.println("split2 : "+Arrays.toString(split2));
		
//		for(int i=0;i<str1.length();i++) {
//			if(str1.charAt(i)!=str2.charAt(i) ) {
//				System.out.println("Strings are not equal.");
//			break;
//		}else {
//			System.out.println("Strings are equal.");
//
//		}
//		
//	}

}
}