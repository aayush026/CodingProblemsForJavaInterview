package codingProblems;

import java.util.LinkedHashMap;
import java.util.Map;

/*Input:  "Java is awesome"
Output:
Words count = 3
Java -> 4
is -> 2
awesome -> 7

Input: "   Hello   World  "
Output:
Words count = 2
Hello -> 5
World -> 5
 */
public class WordsInSentenceCorrespondingToEachChar {
	public static Map<String, Integer> countWordsAndCharacters(String s) {
		  String[] words = s.trim().split("\\s+");
		    Map<String, Integer> map = new LinkedHashMap<>();

		    for (String word : words) {
		        map.put(word, word.length());
		    }

		    return map;
	}

	public static void main(String[] args) {
		Map<String, Integer> result = countWordsAndCharacters("   Java   is awesome  ");

		System.out.println("Words count = " + result.size());
		result.forEach((word, count) -> System.out.println(word + " -> " + count));
	}
}
