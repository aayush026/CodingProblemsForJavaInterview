package codingProblems;

import java.util.Arrays;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

public class DifferentWaysToSplitString {
	public static void main(String[] args) {

		// String class split method
		//Pattern.compile(regex).splitAsStream(string)
		//String tokenizer
		//StringUtils.split(String,"expr")
		//Splitter.on("-").split(s)
		
		String str="091-1234567890";
		
		//1
		String[] split = str.split("-");
		System.out.println("Splitted string :  "+Arrays.toString(split));
	
	    //2
		System.out.println("*******");
		Pattern.compile("-").splitAsStream(str).forEach(System.out::println );
		
		//3
		System.out.println("*******");
		StringTokenizer stringTokenizer = new StringTokenizer(str,"-");
		while(stringTokenizer.hasMoreTokens()) {
			String nextToken = stringTokenizer.nextToken();
			System.out.println(nextToken);
			
			//4
//			Iterable<String>results=Splitter.on("-").split(str);
//			for(String result:results) {
//				System.out.println(result);
//			}
		}
	}
}
